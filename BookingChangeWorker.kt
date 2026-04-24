package com.example.flightlogger

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import org.json.JSONObject
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class BookingChangeWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    companion object {
        private const val TAG = "BookingChangeWorker"
        private const val PREFS_NAME = "booking_watch"
        private const val KEY_SNAPSHOT_JSON = "snapshot_json"
        private const val KEY_MISS_COUNTS_JSON = "miss_counts_json"
        private const val CHANNEL_ID = "booking_changes"
        private const val REQUIRED_MISSES_FOR_DELETE = 2
    }

    override suspend fun doWork(): Result {
        return try {
            createNotificationChannel()

            val prefs = applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val client = createApolloClient()

            val zone = ZoneId.of("Europe/Budapest")
            val from = LocalDate.now(zone).toString()
            val to = LocalDate.now(zone).plusMonths(12).plusDays(1).toString()

            val allNodes = mutableListOf<GetBookingsQuery.Node>()
            var cursor: String? = null
            var hasNextPage: Boolean

            do {
                val response = client.query(
                    GetBookingsQuery(
                        from = Optional.present(from),
                        to = Optional.present(to),
                        after = cursor?.let { Optional.present(it) } ?: Optional.Absent
                    )
                ).execute()

                val page = response.data?.bookings
                allNodes += page?.nodes?.filterNotNull().orEmpty()
                hasNextPage = page?.pageInfo?.hasNextPage == true
                cursor = page?.pageInfo?.endCursor
            } while (hasNextPage && cursor != null)

            val currentMap = allNodes
                .filter { it.onBooking != null }
                .associate { node ->
                    val id = node.onBooking!!.id
                    id to bookingSnapshot(node)
                }

            val previousMap = parseSnapshotMap(prefs.getString(KEY_SNAPSHOT_JSON, null))
            val missCounts = parseMissCounts(prefs.getString(KEY_MISS_COUNTS_JSON, null)).toMutableMap()

            if (previousMap.isEmpty()) {
                Log.d(TAG, "Initial watcher seed with ${currentMap.size} bookings")
                saveSnapshotAndMissCounts(prefs, currentMap, emptyMap())
                return Result.success()
            }

            Log.d(TAG, "Previous snapshot: ${JSONObject(previousMap.mapValues { it.value.toJson() }).toString()}")
            Log.d(TAG, "Current snapshot: ${JSONObject(currentMap.mapValues { it.value.toJson() }).toString()}")

            val added = currentMap.keys - previousMap.keys
            val missingNow = previousMap.keys - currentMap.keys
            val common = currentMap.keys.intersect(previousMap.keys)
            val changed = common.filter { previousMap[it]?.fingerprint != currentMap[it]?.fingerprint }

            added.forEach { id ->
                val snap = currentMap[id] ?: return@forEach
                Log.i(TAG, "Added booking id=$id new=${snap.toJson()}")
                notifyBookingEvent(
                    title = "Booking added",
                    message = snap.shortText()
                )
            }

            changed.forEach { id ->
                val oldSnap = previousMap[id]
                val newSnap = currentMap[id] ?: return@forEach
                Log.i(TAG, "Changed booking id=$id old=${oldSnap?.toJson()} new=${newSnap.toJson()}")
                notifyBookingEvent(
                    title = "Booking changed",
                    message = newSnap.shortText()
                )
            }

            missingNow.forEach { id ->
                val newCount = (missCounts[id] ?: 0) + 1
                missCounts[id] = newCount

                val oldSnap = previousMap[id]
                Log.w(
                    TAG,
                    "Missing booking id=$id missCount=$newCount old=${oldSnap?.toJson()} currentSnapshotHas=${currentMap.containsKey(id)}"
                )

                if (newCount >= REQUIRED_MISSES_FOR_DELETE) {
                    notifyBookingEvent(
                        title = "Booking removed",
                        message = oldSnap?.shortText() ?: "Booking ID $id was removed."
                    )
                    missCounts.remove(id)
                }
            }

            currentMap.keys.forEach { id ->
                missCounts.remove(id)
            }

            val retainedMissCounts = missCounts.filterKeys { it in currentMap.keys || it in previousMap.keys }
            saveSnapshotAndMissCounts(prefs, currentMap, retainedMissCounts)

            Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "Watcher failed", e)
            Result.retry()
        }
    }

    private fun createApolloClient(): ApolloClient {
        return ApolloClient.Builder()
            .serverUrl("https://api.flightlogger.net/graphql")
            .addHttpHeader("Authorization", "Bearer 807ba172225f1cb2a33195dc1cf61cbe")
            .build()
    }

    private data class BookingSnapshot(
        val id: String,
        val type: String,
        val subject: String,
        val location: String,
        val startsAtIso: String,
        val endsAtIso: String,
        val comment: String,
        val fingerprint: String
    ) {
        fun shortText(): String {
            val zone = ZoneId.of("Europe/Budapest")
            val startText = try {
                startsAtIso.takeIf { it.isNotBlank() }
                    ?.let { ZonedDateTime.parse(it) }
                    ?.withZoneSameInstant(zone)
                    ?.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ENGLISH))
            } catch (_: Exception) {
                null
            } ?: "Unknown time"

            return listOf(startText, subject.ifBlank { type }, location.takeIf { it.isNotBlank() })
                .filterNotNull()
                .joinToString(" • ")
        }

        fun toJson(): JSONObject {
            return JSONObject().apply {
                put("id", id)
                put("type", type)
                put("subject", subject)
                put("location", location)
                put("startsAtIso", startsAtIso)
                put("endsAtIso", endsAtIso)
                put("comment", comment)
                put("fingerprint", fingerprint)
            }
        }
    }

    private fun bookingSnapshot(node: GetBookingsQuery.Node): BookingSnapshot {
        val booking = node.onBooking
        val type = node.__typename.orEmpty()

        val subject = (
                node.onClassTheoryBooking?.subject?.ifBlank { null }
                    ?: node.onProgressTestBooking?.subject?.ifBlank { null }
                    ?: node.onClassTheoryBooking?.theoryCourse?.name?.ifBlank { null }
                    ?: booking?.comment?.ifBlank { null }
                    ?: type
                ).orEmpty()

        val location = node.onClassTheoryBooking?.classroom?.name
            ?: node.onProgressTestBooking?.classroom?.name
            ?: node.onMeetingBooking?.classroom?.name
            ?: node.onSingleStudentBooking?.aircraft?.callSign
            ?: node.onMultiStudentBooking?.aircraft?.callSign
            ?: node.onRentalBooking?.aircraft?.callSign
            ?: node.onMaintenanceBooking?.aircraft?.callSign
            ?: node.onOperationBooking?.customer?.name
            ?: ""

        val startsAtIso = booking?.startsAt?.toString().orEmpty()
        val endsAtIso = booking?.endsAt?.toString().orEmpty()
        val comment = booking?.comment.orEmpty()

        val fingerprint = listOf(
            type,
            startsAtIso,
            endsAtIso,
            subject,
            comment,
            location
        ).joinToString("||")

        return BookingSnapshot(
            id = booking?.id.orEmpty(),
            type = type,
            subject = subject,
            location = location,
            startsAtIso = startsAtIso,
            endsAtIso = endsAtIso,
            comment = comment,
            fingerprint = fingerprint
        )
    }

    private fun parseSnapshotMap(json: String?): Map<String, BookingSnapshot> {
        if (json.isNullOrBlank()) return emptyMap()

        return try {
            val root = JSONObject(json)
            buildMap {
                root.keys().forEach { id ->
                    val obj = root.optJSONObject(id) ?: return@forEach
                    put(
                        id,
                        BookingSnapshot(
                            id = obj.optString("id"),
                            type = obj.optString("type"),
                            subject = obj.optString("subject"),
                            location = obj.optString("location"),
                            startsAtIso = obj.optString("startsAtIso"),
                            endsAtIso = obj.optString("endsAtIso"),
                            comment = obj.optString("comment"),
                            fingerprint = obj.optString("fingerprint")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun parseMissCounts(json: String?): Map<String, Int> {
        if (json.isNullOrBlank()) return emptyMap()

        return try {
            val root = JSONObject(json)
            buildMap {
                root.keys().forEach { id ->
                    put(id, root.optInt(id, 0))
                }
            }
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun saveSnapshotAndMissCounts(
        prefs: android.content.SharedPreferences,
        snapshot: Map<String, BookingSnapshot>,
        missCounts: Map<String, Int>
    ) {
        val snapshotJson = JSONObject()
        snapshot.forEach { (id, snap) ->
            snapshotJson.put(id, snap.toJson())
        }

        val missJson = JSONObject()
        missCounts.forEach { (id, count) ->
            missJson.put(id, count)
        }

        prefs.edit()
            .putString(KEY_SNAPSHOT_JSON, snapshotJson.toString())
            .putString(KEY_MISS_COUNTS_JSON, missJson.toString())
            .apply()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Booking changes",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private fun notifyBookingEvent(title: String, message: String) {
        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(applicationContext)
                .notify((System.currentTimeMillis() % Int.MAX_VALUE).toInt(), notification)
        } catch (_: SecurityException) {
        }
    }
}
