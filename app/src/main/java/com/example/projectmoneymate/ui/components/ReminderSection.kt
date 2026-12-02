package com.example.projectmoneymate.ui.components

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projectmoneymate.viewmodel.SettingsViewModel
import com.example.projectmoneymate.work.NotificationHelper

@Composable
fun ReminderSection(viewModel: SettingsViewModel = viewModel()) {
    val context = LocalContext.current
    val enabled by viewModel.reminderEnabled.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        viewModel.setReminderEnabled(granted)
    }

    SettingsCard(
        title = "Daily reminder",
        description = "WorkManager shows a notification once a day, even when the app is closed"
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Remind me every day", modifier = Modifier.weight(1f))
            Switch(
                checked = enabled,
                onCheckedChange = { checked ->
                    if (checked && !NotificationHelper.hasPermission(context)) {
                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        viewModel.setReminderEnabled(checked)
                    }
                }
            )
        }

        OutlinedButton(
            onClick = {
                if (NotificationHelper.hasPermission(context)) {
                    viewModel.sendTestReminder()
                } else {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        ) {
            Text("Send test notification")
        }
    }
}