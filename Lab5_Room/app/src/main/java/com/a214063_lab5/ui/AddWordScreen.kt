package com.a214063_lab5.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.a214063_lab5.ui.theme.LearnLeafTheme

// SCREEN 6 – Add Word (Form Input): the learner types a word and its meaning.
// Like WelcomeScreen it is stateless: the typed text lives in the ViewModel.
@Composable
fun AddWordScreen(
    word: String,
    meaning: String,
    onWordChange: (String) -> Unit,
    onMeaningChange: (String) -> Unit,
    onSaveClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Save a word you learned today", style = MaterialTheme.typography.titleLarge)
        Text(
            text = "It is saved on your phone, so it stays even after you close the app.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedTextField(
            value = word,                    // value is stored in the ViewModel
            onValueChange = onWordChange,    // every key press -> viewModel.updateDraftWord()
            label = { Text("English word") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = meaning,
            onValueChange = onMeaningChange,
            label = { Text("Meaning") },
            modifier = Modifier.fillMaxWidth()
        )
        // Button is disabled until both boxes are filled in
        Button(
            onClick = onSaveClicked,
            enabled = word.isNotBlank() && meaning.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save word")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddWordScreenPreview() {
    LearnLeafTheme {
        AddWordScreen(
            word = "library",
            meaning = "a place to borrow books",
            onWordChange = {},
            onMeaningChange = {},
            onSaveClicked = {}
        )
    }
}
