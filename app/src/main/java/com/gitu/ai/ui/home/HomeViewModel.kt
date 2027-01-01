package com.gitu.ai.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class HomeViewModel(private val saved: SavedStateHandle) : ViewModel() {
    var input by mutableStateOf(saved.get<String>("input") ?: "")
        private set

    fun onInputChange(value: String) {
        input = value
        saved["input"] = value
    }

    /** Returns the trimmed message and clears the box, or null if blank. */
    fun takeMessage(): String? {
        val message = input.trim()
        if (message.isEmpty()) return null
        onInputChange("")
        return message
    }
}
