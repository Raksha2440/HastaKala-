package com.genspark.hastakalashop.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.genspark.hastakalashop.util.NotificationUtils

class DailyReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        NotificationUtils.showDailyReminder(applicationContext)
        return Result.success()
    }
}
