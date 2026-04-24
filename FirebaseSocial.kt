/*package com.example.flightlogger

import android.content.Context
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await
import java.util.Locale

private const val PREF_SHARE_BOOKINGS = "share_bookings"
private const val PREF_SOCIAL_DISPLAY_NAME = "social_display_name"

private fun socialPrefs(context: Context) =
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

fun loadShareBookings(context: Context): Boolean =
    socialPrefs(context).getBoolean(PREF_SHARE_BOOKINGS, false)

fun saveShareBookingsLocal(context: Context, enabled: Boolean) {
    socialPrefs(context).edit().putBoolean(PREF_SHARE_BOOKINGS, enabled).apply()
}

fun loadSocialDisplayName(context: Context): String =
    socialPrefs(context).getString(PREF_SOCIAL_DISPLAY_NAME, "")?.trim().orEmpty()

fun saveSocialDisplayNameLocal(context: Context, value: String) {
    socialPrefs(context).edit().putString(PREF_SOCIAL_DISPLAY_NAME, value.trim()).apply()
}

data class PublicUser(
    val uid: String,
    val email: String,
    val displayName: String,
    val shareBookings: Boolean
)

data class FriendRequestUi(
    val id: String,
    val fromUid: String,
    val toUid: String,
    val fromDisplayName: String,
    val toDisplayName: String,
    val status: String
)

data class FriendUi(
    val uid: String,
    val displayName: String
)

data class FriendFeedItem(
    val ownerUid: String,
    val ownerDisplayName: String,
    val booking: CachedBookingUi
)

object FirebaseSocial {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val db: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    fun currentUser(): FirebaseUser? = auth.currentUser
    fun isSignedIn(): Boolean = auth.currentUser != null

    private fun users() = db.collection("users")
    private fun publicUsers() = db.collection("publicUsers")
    private fun friendRequests() = db.collection("friendRequests")

    private fun emailLower(value: String): String =
        value.trim().lowercase(Locale.ENGLISH)

    private fun cleanDisplayName(raw: String, email: String): String =
        raw.trim().ifBlank { email.substringBefore("@").ifBlank { "Pilot" } }

    private fun pairId(a: String, b: String): String =
        listOf(a, b).sorted().joinToString("_")

    suspend fun signIn(email: String, password: String) {
        auth.signInWithEmailAndPassword(email.trim(), password).await()
    }

    suspend fun register(context: Context, email: String, password: String, displayName: String) {
        val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
        val user = checkNotNull(result.user)
        val cleanName = cleanDisplayName(displayName, email)
        saveSocialDisplayNameLocal(context, cleanName)
        saveShareBookingsLocal(context, false)
        upsertProfiles(
            uid = user.uid,
            email = email.trim(),
            displayName = cleanName,
            shareBookings = false
        )
    }

    fun signOut() {
        auth.signOut()
    }

    suspend fun syncLocalProfile(context: Context) {
        val user = auth.currentUser ?: return
        val email = user.email.orEmpty()
        val displayName = cleanDisplayName(loadSocialDisplayName(context), email)
        val shareBookings = loadShareBookings(context)
        upsertProfiles(
            uid = user.uid,
            email = email,
            displayName = displayName,
            shareBookings = shareBookings
        )
    }

    suspend fun updateDisplayName(context: Context, displayName: String) {
        val user = auth.currentUser ?: return
        val email = user.email.orEmpty()
        val cleanName = cleanDisplayName(displayName, email)

        saveSocialDisplayNameLocal(context, cleanName)

        users().document(user.uid).set(
            mapOf(
                "email" to email,
                "displayName" to cleanName,
                "displayNameLower" to cleanName.lowercase(Locale.ENGLISH)
            ),
            SetOptions.merge()
        ).await()

        publicUsers().document(user.uid).set(
            mapOf(
                "email" to email,
                "emailLower" to emailLower(email),
                "displayName" to cleanName,
                "displayNameLower" to cleanName.lowercase(Locale.ENGLISH)
            ),
            SetOptions.merge()
        ).await()

        val sharedDocs = users().document(user.uid).collection("sharedBookings").get().await()
        if (sharedDocs.documents.isNotEmpty()) {
            val batch = db.batch()
            sharedDocs.documents.forEach { doc ->
                batch.set(
                    doc.reference,
                    mapOf("ownerDisplayName" to cleanName),
                    SetOptions.merge()
                )
            }
            batch.commit().await()
        }
    }

    suspend fun updateShareBookings(context: Context, enabled: Boolean) {
        val user = auth.currentUser ?: run {
            saveShareBookingsLocal(context, enabled)
            return
        }

        saveShareBookingsLocal(context, enabled)

        val email = user.email.orEmpty()
        val displayName = cleanDisplayName(loadSocialDisplayName(context), email)

        upsertProfiles(
            uid = user.uid,
            email = email,
            displayName = displayName,
            shareBookings = enabled
        )
    }

    private suspend fun upsertProfiles(
        uid: String,
        email: String,
        displayName: String,
        shareBookings: Boolean
    ) {
        users().document(uid).set(
            mapOf(
                "email" to email,
                "displayName" to displayName,
                "displayNameLower" to displayName.lowercase(Locale.ENGLISH),
                "shareBookings" to shareBookings,
                "updatedAt" to FieldValue.serverTimestamp()
            ),
            SetOptions.merge()
        ).await()

        publicUsers().document(uid).set(
            mapOf(
                "email" to email,
                "emailLower" to emailLower(email),
                "displayName" to displayName,
                "displayNameLower" to displayName.lowercase(Locale.ENGLISH),
                "shareBookings" to shareBookings,
                "updatedAt" to FieldValue.serverTimestamp()
            ),
            SetOptions.merge()
        ).await()
    }

    suspend fun searchUserByEmail(email: String): PublicUser? {
        val me = auth.currentUser ?: return null
        val snapshot = publicUsers()
            .whereEqualTo("emailLower", emailLower(email))
            .limit(1)
            .get()
            .await()

        val doc = snapshot.documents.firstOrNull() ?: return null
        if (doc.id == me.uid) return null

        return PublicUser(
            uid = doc.id,
            email = doc.getString("email").orEmpty(),
            displayName = doc.getString("displayName").orEmpty(),
            shareBookings = doc.getBoolean("shareBookings") == true
        )
    }

    suspend fun sendFriendRequest(target: PublicUserUi) {
        val currentUid = FirebaseAuth.getInstance().currentUser?.uid
            ?: error("Not signed in")

        if (target.uid == currentUid) error("You cannot add yourself")

        val requestId = "${currentUid}_${target.uid}"

        FirebaseFirestore.getInstance()
            .collection("friendRequests")
            .document(requestId)
            .set(
                mapOf(
                    "fromUid" to currentUid,
                    "toUid" to target.uid,
                    "createdAt" to FieldValue.serverTimestamp()
                )
            )
            .await()
    }

    suspend fun loadIncomingRequests(): List<FriendRequestUi> {
        val me = auth.currentUser ?: return emptyList()
        val snapshot = friendRequests()
            .whereEqualTo("toUid", me.uid)
            .get()
            .await()

        return snapshot.documents
            .mapNotNull { doc ->
                val status = doc.getString("status").orEmpty()
                if (status != "pending") return@mapNotNull null

                FriendRequestUi(
                    id = doc.id,
                    fromUid = doc.getString("fromUid").orEmpty(),
                    toUid = doc.getString("toUid").orEmpty(),
                    fromDisplayName = doc.getString("fromDisplayName").orEmpty(),
                    toDisplayName = doc.getString("toDisplayName").orEmpty(),
                    status = status
                )
            }
            .sortedBy { it.fromDisplayName.lowercase(Locale.ENGLISH) }
    }

    suspend fun acceptRequest(request: FriendRequestUi) {
        Firebase.functions
            .getHttpsCallable("acceptFriendRequest")
            .call(
                hashMapOf(
                    "fromUid" to request.fromUid
                )
            )
            .await()
    }

    suspend fun declineRequest(request: FriendRequestUi) {
        val me = auth.currentUser ?: return
        if (request.toUid != me.uid) return

        friendRequests().document(request.id).set(
            mapOf(
                "status" to "declined",
                "declinedAt" to FieldValue.serverTimestamp()
            ),
            SetOptions.merge()
        ).await()
    }

    suspend fun loadFriends(): List<FriendUi> {
        val me = auth.currentUser ?: return emptyList()
        val snapshot = users().document(me.uid).collection("friends").get().await()

        return snapshot.documents
            .map {
                FriendUi(
                    uid = it.getString("uid").orEmpty().ifBlank { it.id },
                    displayName = it.getString("displayName").orEmpty().ifBlank { "Friend" }
                )
            }
            .sortedBy { it.displayName.lowercase(Locale.ENGLISH) }
    }

    suspend fun removeFriend(friendUid: String) {
        val me = auth.currentUser ?: return
        val batch = db.batch()
        batch.delete(users().document(me.uid).collection("friends").document(friendUid))
        batch.delete(users().document(friendUid).collection("friends").document(me.uid))
        batch.commit().await()
    }

    suspend fun syncSharedBookings(context: Context, bookings: List<CachedBookingUi>) {
        val me = auth.currentUser ?: return
        val shareEnabled = loadShareBookings(context)

        val mePublic = publicUsers().document(me.uid).get().await()
        val ownerDisplayName = mePublic.getString("displayName")
            .orEmpty()
            .ifBlank { me.email.orEmpty().substringBefore("@").ifBlank { "Pilot" } }

        val collection = users().document(me.uid).collection("sharedBookings")
        val existing = collection.get().await()

        val batch = db.batch()
        existing.documents.forEach { batch.delete(it.reference) }

        if (shareEnabled) {
            bookings.forEach { item ->
                batch.set(
                    collection.document(item.id),
                    mapOf(
                        "id" to item.id,
                        "ownerUid" to me.uid,
                        "ownerDisplayName" to ownerDisplayName,
                        "dateHeader" to item.dateHeader,
                        "categoryLabel" to item.categoryLabel,
                        "subject" to item.subject,
                        "timeDisplay" to item.timeDisplay,
                        "dayCounterText" to item.dayCounterText,
                        "details" to item.details,
                        "rawNote" to "",
                        "startsAtIso" to item.startsAtIso,
                        "endsAtIso" to item.endsAtIso,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }
        }

        batch.commit().await()
    }

    suspend fun loadFriendsFeed(): List<FriendFeedItem> {
        val friends = loadFriends()
        val result = mutableListOf<FriendFeedItem>()

        for (friend in friends) {
            val publicDoc = publicUsers().document(friend.uid).get().await()
            val sharing = publicDoc.getBoolean("shareBookings") == true
            if (!sharing) continue

            val sharedDocs = users().document(friend.uid).collection("sharedBookings").get().await()

            sharedDocs.documents.forEach { doc ->
                val id = doc.getString("id").orEmpty()
                if (id.isBlank()) return@forEach

                val booking = CachedBookingUi(
                    id = id,
                    dateHeader = doc.getString("dateHeader").orEmpty(),
                    categoryLabel = doc.getString("categoryLabel").orEmpty(),
                    subject = doc.getString("subject").orEmpty(),
                    timeDisplay = doc.getString("timeDisplay").orEmpty(),
                    dayCounterText = doc.getString("dayCounterText")
                        ?.takeIf { it.isNotBlank() && it != "null" },
                    details = doc.getString("details").orEmpty(),
                    rawNote = "",
                    startsAtIso = doc.getString("startsAtIso")
                        ?.takeIf { it.isNotBlank() && it != "null" },
                    endsAtIso = doc.getString("endsAtIso")
                        ?.takeIf { it.isNotBlank() && it != "null" }
                )

                result += FriendFeedItem(
                    ownerUid = friend.uid,
                    ownerDisplayName = publicDoc.getString("displayName").orEmpty()
                        .ifBlank { friend.displayName },
                    booking = booking
                )
            }
        }

        return result.sortedBy { it.booking.startsAtIso.orEmpty() }
    }
}
*/
