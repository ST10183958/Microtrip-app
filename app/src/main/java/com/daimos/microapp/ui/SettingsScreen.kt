package com.prog7313.sandbox.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prog7313.sandbox.viewmodel.AppThemeViewModel

@Composable
fun SettingsScreen(themeVm: AppThemeViewModel) {
    val darkModeEnabled = themeVm.darkMode.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Dark mode",
                style = MaterialTheme.typography.bodyLarge
            )

            Switch(
                checked = darkModeEnabled,
                onCheckedChange = { themeVm.setDarkMode(it) }
            )
        }
    }
}