package com.prog7313.sandbox.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AppThemeViewModel : ViewModel() {

    private val _darkMode = mutableStateOf(true)
    val darkMode: State<Boolean> = _darkMode

    fun setDarkMode(enabled: Boolean) {
        _darkMode.value = enabled
    }

    fun toggle() {
        _darkMode.value = !_darkMode.value
    }
}