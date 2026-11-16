package com.example.studyplanner

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class ReminderWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val dao = StudyDatabase
                .getDatabase(applicationContext)
                .studyTaskDao()

            val unfinished = dao.countUnfinished()

            if (unfinished > 0) {
                createReminderChannel(applicationContext)
                showReminder(applicationContext, unfinished)
            }

            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}