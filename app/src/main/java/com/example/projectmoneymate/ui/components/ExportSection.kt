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
import com.example.projectmoneymate.viewmodel.ExportUiState
import com.example.projectmoneymate.viewmodel.ExportViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ExportSection(viewModel: ExportViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri != null) viewModel.export(uri)
    }

    SettingsCard(
        title = "Export expenses",
        description = "Save all expenses to a CSV file that opens in Excel or Google Sheets"
    ) {
        Button(
            onClick = {
                val date = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                launcher.launch("moneymate_$date.csv")
            },
            enabled = state !is ExportUiState.InProgress
        ) {
            Text("Export to CSV")
        }

        when (val current = state) {
            ExportUiState.Idle -> {}
            ExportUiState.InProgress -> Text("Exporting…")
            is ExportUiState.Success -> Text(
                text = "Exported ${current.count} expenses",
                color = MaterialTheme.colorScheme.primary
            )
            is ExportUiState.Error -> Text(
                text = current.message,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}