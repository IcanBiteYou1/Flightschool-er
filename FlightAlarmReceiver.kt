package com.example.flightlogger

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class FlightAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // Grab the specific message we passed to the alarm
        val message = intent.getStringExtra("MESSAGE") ?: "You have a flight in exactly 1 hour!"

        // Show the notification!
        NotificationHelper.sendNotification(context, "Upcoming Flight!", message)
    }
}