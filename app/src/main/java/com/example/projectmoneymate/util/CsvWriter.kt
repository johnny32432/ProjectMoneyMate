package com.example.projectmoneymate.util

import com.example.projectmoneymate.data.Expense
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object CsvWriter {

    const val HEADER = "title,amount,category,date,note"
    const val DATE_PATTERN = "yyyy-MM-dd HH:mm"

    fun toCsv(expenses: List<Expense>): String = buildString {
        appendLine(HEADER)
        expenses.forEach { expense ->
            val row = listOf(
                escape(expense.title),
                expense.amount.toString(),
                expense.category.name,
                formatDate(expense.date),
                escape(expense.note)
            )
            appendLine(row.joinToString(","))
        }
    }

    private fun formatDate(millis: Long): String =
        SimpleDateFormat(DATE_PATTERN, Locale.US).format(Date(millis))

    private fun escape(value: String): String =
        if (value.contains(',') || value.contains('"') || value.contains('\n')) {
            "\"" + value.replace("\"", "\"\"") + "\""
        } else {
            value
        }
}