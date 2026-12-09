package com.example.hanna_tkachenko_dec_9_2026.input

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hanna_tkachenko_dec_9_2026.R
import com.example.hanna_tkachenko_dec_9_2026.ui.theme.Hanna_Tkachenko_Dec_9_2026Theme

@Composable
fun TextEchoScreen(modifier: Modifier = Modifier) {
    val viewModel: TextEchoViewModel = viewModel()
    val submittedText by viewModel.submittedText.collectAsStateWithLifecycle()
    var inputText by remember { mutableStateOf("") }

    TextEchoContent(
        modifier = modifier,
        inputText = inputText,
        submittedText = submittedText,
        onInputChange = { inputText = it },
        onSubmit = {
            viewModel.onSubmit(inputText)
            inputText = ""
        },
    )
}

@Composable
private fun TextEchoContent(
    inputText: String,
    submittedText: String,
    onInputChange: (String) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.screen_padding)),
    ) {
        Text(
            text = stringResource(R.string.submitted_text_prefix, submittedText),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Left
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.vertical_space)))
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = inputText,
            onValueChange = onInputChange,
            label = { Text(stringResource(R.string.input_field_label)) },
            placeholder = { Text(stringResource(R.string.input_field_placeholder)) },
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.button_to_result_spacing)))
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = inputText.isNotEmpty(),
            onClick = onSubmit,
        ) {
            Text(stringResource(R.string.submit_button))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTextEchoScreen() {
    Hanna_Tkachenko_Dec_9_2026Theme {
        TextEchoContent(
            inputText = "Hello",
            submittedText = "Hello",
            onInputChange = {},
            onSubmit = {}
        )
    }
}