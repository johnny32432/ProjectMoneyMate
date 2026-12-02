package com.example.projectmoneymate.data

import android.content.Context
import android.net.Uri
import com.example.projectmoneymate.util.CsvParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

class ImportRepository(private val context: Context) {

    suspend fun importFromUri(uri: Uri): CsvParser.ParseResult = withContext(Dispatchers.IO) {
        val text = context.contentResolver.openInputStream(uri)
            ?.bufferedReader()
            ?.use { reader -> reader.readText() }
            ?: throw IOException("Cannot open file")
        val result = CsvParser.parse(text)
        ExpenseRepository.addAll(result.expenses)
        result
    }
}