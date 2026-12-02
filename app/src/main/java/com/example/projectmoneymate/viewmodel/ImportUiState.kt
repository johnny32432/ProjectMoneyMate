package com.example.projectmoneymate.viewmodel

sealed interface ImportUiState {
    data object Idle : ImportUiState
    data object InProgress : ImportUiState
    data class Success(val imported: Int, val skipped: Int) : ImportUiState
    data class Error(val message: String) : ImportUiState
}