package com.example.projectmoneymate.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectmoneymate.data.ImportRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ImportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ImportRepository(application)

    private val _uiState = MutableStateFlow<ImportUiState>(ImportUiState.Idle)
    val uiState: StateFlow<ImportUiState> = _uiState.asStateFlow()

    fun import(uri: Uri) {
        viewModelScope.launch {
            _uiState.value = ImportUiState.InProgress
            _uiState.value = try {
                val result = repository.importFromUri(uri)
                if (result.expenses.isEmpty()) {
                    ImportUiState.Error("No valid expenses found in the file")
                } else {
                    ImportUiState.Success(result.expenses.size, result.skipped)
                }
            } catch (e: Exception) {
                ImportUiState.Error("Import failed: ${e.localizedMessage}")
            }
        }
    }
}