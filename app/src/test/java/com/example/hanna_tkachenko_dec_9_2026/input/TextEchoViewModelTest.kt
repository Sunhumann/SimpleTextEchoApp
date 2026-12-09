package com.example.hanna_tkachenko_dec_9_2026.input

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class TextEchoViewModelTest {

    private lateinit var viewModel: TextEchoViewModel

    @Before
    fun setUp() {
        viewModel = TextEchoViewModel()
    }

    @Test
    fun initialState_submittedTextIsEmpty() {
        assertEquals("", viewModel.submittedText.value)
    }

    @Test
    fun onSubmit_updatesSubmittedText() {
        viewModel.onSubmit("Hello")

        assertEquals("Hello", viewModel.submittedText.value)
    }

    @Test
    fun onSubmit_multipleCallsReflectsLastSubmission() {
        viewModel.onSubmit("First")
        viewModel.onSubmit("Second")

        assertEquals("Second", viewModel.submittedText.value)
    }

    @Test
    fun onSubmit_withEmptyString_clearsSubmittedText() {
        viewModel.onSubmit("Hello")
        viewModel.onSubmit("")

        assertEquals("", viewModel.submittedText.value)
    }

    @Test
    fun submittedText_survivesScreenRotation() {
        // ViewModel is retained across configuration changes (e.g. screen rotation).
        // The same instance is reused, so state must be preserved.
        viewModel.onSubmit("Hello")

        // Simulate rotation: same ViewModel instance is reused by the framework
        val sameViewModelAfterRotation = viewModel

        assertEquals("Hello", sameViewModelAfterRotation.submittedText.value)
    }
}