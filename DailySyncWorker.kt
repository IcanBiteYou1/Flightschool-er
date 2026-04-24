package com.example.flightlogger

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import java.time.LocalDate
import java.time.ZoneId

class DailySyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val settings = loadReminderSettings(applicationContext)
        if (!settings.nextDayEnabled) return Result.success()

        val zone = ZoneId.of("Europe/Budapest")
        val tomorrow = LocalDate.now(zone).plusDays(1)

        val tomorrowBookings = loadCachedBookings(applicationContext)
            .filter { item ->
                item.startsAtIso
                    ?.let(::parseZdt)
                    ?.withZoneSameInstant(zone)
                    ?.toLocalDate() == tomorrow
            }
            .sortedBy { item ->
                item.startsAtIso
                    ?.let(::parseZdt)
                    ?.withZoneSameInstant(zone)
                    ?.toInstant()
            }

        if (tomorrowBookings.isEmpty()) return Result.success()

        val message = tomorrowBookings.joinToString("\n") { item ->
            "${item.timeDisplay} • ${item.subject}"
        }

        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInputData(
                workDataOf(
                    "title" to "Tomorrow's bookings",
                    "message" to message
                )
            )
            .build()

        WorkManager.getInstance(applicationContext).enqueue(request)
        return Result.success()
    }
}
