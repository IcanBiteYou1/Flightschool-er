package com.example.flightlogger

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class AnnouncementWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return try {
            val prefs = applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val raw = httpGet(ANNOUNCEMENT_MANIFEST_URL)
            val announcement = announcementFromJson(raw) ?: return Result.success()

            val lastId = prefs.getString(PREF_LAST_ANNOUNCEMENT_ID, null)

            if (!announcement.enabled) {
                prefs.edit()
                    .putString(PREF_LAST_ANNOUNCEMENT_JSON, raw)
                    .putString(PREF_LAST_ANNOUNCEMENT_ID, announcement.id)
                    .apply()
                return Result.success()
            }

            val shouldNotify = lastId == null || announcement.id != lastId

            if (shouldNotify) {
                createAnnouncementChannel()

                if (
                    Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                    ContextCompat.checkSelfPermission(
                        applicationContext,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    val openIntent = Intent(applicationContext, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    }

                    val pendingIntent = PendingIntent.getActivity(
                        applicationContext,
                        announcement.id.hashCode(),
                        openIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                    )

                    val notification = NotificationCompat.Builder(
                        applicationContext,
                        ANNOUNCEMENT_CHANNEL_ID
                    )
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle(announcement.title)
                        .setContentText(announcement.body)
                        .setStyle(NotificationCompat.BigTextStyle().bigText(announcement.body))
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setAutoCancel(true)
                        .setContentIntent(pendingIntent)
                        .build()

                    NotificationManagerCompat.from(applicationContext)
                        .notify(announcement.id.hashCode(), notification)
                }
            }

            prefs.edit()
                .putString(PREF_LAST_ANNOUNCEMENT_JSON, raw)
                .putString(PREF_LAST_ANNOUNCEMENT_ID, announcement.id)
                .apply()

            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }

    private fun createAnnouncementChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = applicationContext
                .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            manager.createNotificationChannel(
                NotificationChannel(
                    ANNOUNCEMENT_CHANNEL_ID,
                    "App announcements",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "FlightLogger announcements"
                }
            )
        }
    }
}
