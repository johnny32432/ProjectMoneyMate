package com.example.projectmoneymate.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectmoneymate.ui.components.AppTopBar
import com.example.projectmoneymate.ui.components.ExportSection
import com.example.projectmoneymate.ui.components.ImportSection
import com.example.projectmoneymate.ui.components.ReminderSection
import com.example.projectmoneymate.ui.components.SettingsCard
import com.example.projectmoneymate.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(viewModel: SettingsViewModel = viewModel()) {
    val darkTheme by viewModel.darkTheme.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(title = "Settings")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SettingsCard(
                title = "Appearance",
                description = "Saved with DataStore and kept after restart"
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Dark theme", modifier = Modifier.weight(1f))
                    Switch(checked = darkTheme, onCheckedChange = viewModel::setDarkTheme)
                }
            }

            ReminderSection()
            ExportSection()
            ImportSection()
        }
    }
}