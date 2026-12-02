package com.example.projectmoneymate.ui.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectmoneymate.viewmodel.ImportUiState
import com.example.projectmoneymate.viewmodel.ImportViewModel

@Composable
fun ImportSection(viewModel: ImportViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) viewModel.import(uri)
    }

    SettingsCard(
        title = "Import expenses",
        description = "Add expenses from a CSV file: title, amount, category, date, note"
    ) {
        Button(
            onClick = { launcher.launch(arrayOf("text/*", "application/octet-stream")) },
            enabled = state !is ImportUiState.InProgress
        ) {
            Text("Import from CSV")
        }

        when (val current = state) {
            ImportUiState.Idle -> {}
            ImportUiState.InProgress -> Text("Importing…")
            is ImportUiState.Success -> Text(
                text = "Imported ${current.imported} expenses, skipped ${current.skipped}",
                color = MaterialTheme.colorScheme.primary
            )
            is ImportUiState.Error -> Text(
                text = current.message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}