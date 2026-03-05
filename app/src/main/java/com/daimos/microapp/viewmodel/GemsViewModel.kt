package com.prog7313.sandbox.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.prog7313.sandbox.data.loadGemsFromAssets
import com.prog7313.sandbox.model.Gem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GemsViewModel(application: Application) : AndroidViewModel(application) {

    private val _gems = MutableStateFlow<List<Gem>>(emptyList())
    val gems: StateFlow<List<Gem>> = _gems.asStateFlow()

    // store bookmarked gem IDs
    private val _bookmarkedIds = MutableStateFlow<Set<Int>>(emptySet())
    val bookmarkedIds: StateFlow<Set<Int>> = _bookmarkedIds.asStateFlow()

    init {
        viewModelScope.launch {
            _gems.value = loadGemsFromAssets(application.applicationContext)
        }
    }

    fun toggleBookmark(gemId: Int) {
        val current = _bookmarkedIds.value
        _bookmarkedIds.value = if (current.contains(gemId)) current - gemId else current + gemId
    }

    fun isBookmarked(gemId: Int): Boolean = _bookmarkedIds.value.contains(gemId)
}