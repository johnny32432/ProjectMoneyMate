package com.example.projectmoneymate.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectmoneymate.data.ExportRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ExportRepository(application)

    private val _uiState = MutableStateFlow<ExportUiState>(ExportUiState.Idle)
    val uiState: StateFlow<ExportUiState> = _uiState.asStateFlow()

    fun export(uri: Uri) {
        viewModelScope.launch {
            _uiState.value = ExportUiState.InProgress
            _uiState.value = try {
                ExportUiState.Success(repository.exportToUri(uri))
            } catch (e: Exception) {
                ExportUiState.Error("Export failed: ${e.localizedMessage}")
            }
        }
    }
}