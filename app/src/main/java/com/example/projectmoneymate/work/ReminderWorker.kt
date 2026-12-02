package com.example.projectmoneymate.work

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.projectmoneymate.data.ExpenseRepository
import java.util.Calendar

class ReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        ExpenseRepository.init(applicationContext)
        val todayTotal = ExpenseRepository.getAllExpenses()
            .filter { isToday(it.date) }
            .sumOf { it.amount }
        NotificationHelper.showReminder(applicationContext, todayTotal)
        return Result.success()
    }

    private fun isToday(millis: Long): Boolean {
        val day = Calendar.getInstance().apply { timeInMillis = millis }
        val today = Calendar.getInstance()
        return day.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                day.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)
    }
}
