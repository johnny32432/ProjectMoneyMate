package com.example.projectmoneymate.viewmodel

sealed interface ExportUiState {
    data object Idle : ExportUiState
    data object InProgress : ExportUiState
    data class Success(val count: Int) : ExportUiState
    data class Error(val message: String) : ExportUiState
}