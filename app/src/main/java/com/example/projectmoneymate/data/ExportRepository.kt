package com.example.projectmoneymate.data

import android.content.Context
import android.net.Uri
import com.example.projectmoneymate.util.CsvWriter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

class ExportRepository(private val context: Context) {

    suspend fun exportToUri(uri: Uri): Int = withContext(Dispatchers.IO) {
        val expenses = ExpenseRepository.getAllExpenses()
        val csv = CsvWriter.toCsv(expenses)
        val stream = context.contentResolver.openOutputStream(uri)
            ?: throw IOException("Cannot open file for writing")
        stream.bufferedWriter().use { writer -> writer.write(csv) }
        expenses.size
    }
}