package com.daimos.microapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.prog7313.sandbox.navigation.NavigationSystem
import com.prog7313.sandbox.theme.SandBoxTheme
import com.prog7313.sandbox.viewmodel.AppThemeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val themeVm = viewModel<AppThemeViewModel>()

            SandBoxTheme(darkTheme = themeVm.darkMode.value) {
                NavigationSystem(
                    onExit = { finish() },
                    themeVm = themeVm
                )
            }
        }
    }
}