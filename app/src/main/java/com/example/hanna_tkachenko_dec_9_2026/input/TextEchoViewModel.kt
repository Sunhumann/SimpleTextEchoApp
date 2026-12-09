package com.example.hanna_tkachenko_dec_9_2026.input

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TextEchoViewModel : ViewModel() {

    private val _submittedText = MutableStateFlow("")
    val submittedText: StateFlow<String> = _submittedText

    fun onSubmit(text: String) {
        _submittedText.value = text
    }
}
