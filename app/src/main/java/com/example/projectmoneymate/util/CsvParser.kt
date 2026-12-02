package com.example.projectmoneymate.util

import com.example.projectmoneymate.data.Category
import com.example.projectmoneymate.data.Expense
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale

object CsvParser {

    private const val DATE_PATTERN = "yyyy-MM-dd HH:mm"

    data class ParseResult(val expenses: List<Expense>, val skipped: Int)

    fun parse(text: String): ParseResult {
        val lines = text.lines().filter { it.isNotBlank() }
        val expenses = mutableListOf<Expense>()
        var skipped = 0

        lines.forEachIndexed { index, line ->
            val cells = splitLine(line)
            val isHeader = index == 0 && cells.firstOrNull()?.trim()?.lowercase() == "title"
            if (!isHeader) {
                val expense = toExpense(cells)
                if (expense != null) expenses.add(expense) else skipped++
            }
        }
        return ParseResult(expenses, skipped)
    }

    private fun toExpense(cells: List<String>): Expense? {
        if (cells.size < 2) return null
        val title = cells[0].trim()
        val amount = cells[1].trim().replace(',', '.').toDoubleOrNull()
        if (title.isEmpty() || amount == null || amount <= 0) return null

        val categoryText = cells.getOrNull(2)?.trim()
        val category = Category.entries.find { it.name.equals(categoryText, ignoreCase = true) } ?: Category.OTHER
        val date = cells.getOrNull(3)?.trim()?.let { parseDate(it) } ?: System.currentTimeMillis()
        val note = cells.getOrNull(4)?.trim().orEmpty()

        return Expense(id = 0, title = title, amount = amount, category = category, date = date, note = note)
    }

    private fun parseDate(value: String): Long? =
        try {
            SimpleDateFormat(DATE_PATTERN, Locale.US).parse(value)?.time
        } catch (e: ParseException) {
            null
        }

    private fun splitLine(line: String): List<String> {
        val result = mutableListOf<String>()
        val current = StringBuilder()
        var inQuotes = false
        var i = 0
        while (i < line.length) {
            val c = line[i]
            when {
                c == '"' && inQuotes && i + 1 < line.length && line[i + 1] == '"' -> {
                    current.append('"')
                    i++
                }
                c == '"' -> inQuotes = !inQuotes
                c == ',' && !inQuotes -> {
                    result.add(current.toString())
                    current.clear()
                }
                else -> current.append(c)
            }
            i++
        }
        result.add(current.toString())
        return result
    }
}