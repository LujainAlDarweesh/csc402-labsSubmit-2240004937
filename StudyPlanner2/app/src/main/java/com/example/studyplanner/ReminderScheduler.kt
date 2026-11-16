package com.example.studyplanner

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

fun scheduleDailyReminder(context: Context) {

    val reminderRequest =
        PeriodicWorkRequestBuilder<ReminderWorker>(
            24,
            TimeUnit.HOURS
        ).build()

    WorkManager.getInstance(context)
        .enqueueUniquePeriodicWork(
            "daily_study_reminder",
            ExistingPeriodicWorkPolicy.KEEP,
            reminderRequest
        )
}