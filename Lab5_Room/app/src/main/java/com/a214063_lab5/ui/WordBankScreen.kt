package com.a214063_lab5.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.a214063_lab5.data.Word
import com.a214063_lab5.ui.theme.LearnLeafTheme

// SCREEN 5 – Word Bank (Summary List): shows every word saved on the Add Word screen.
// The list comes from the ViewModel, so it is the SAME list the Home screen counts.
@Composable
fun WordBankScreen(
    words: List<Word>,
    onAddClicked: () -> Unit,
    onDeleteClicked: (Word) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "${words.size} words saved",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (words.isEmpty()) {
            Text(
                text = "No words yet. Tap \"Add a new word\" to save your first one.",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(words, key = { it.id }) { word ->
                    WordCard(word = word, onDeleteClicked = { onDeleteClicked(word) })
                }
            }
        }
        Button(onClick = onAddClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Add a new word")
        }
    }
}

@Composable
fun WordCard(word: Word, onDeleteClicked: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = word.text,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(text = word.meaning, style = MaterialTheme.typography.bodyMedium)
            }
            TextButton(onClick = onDeleteClicked) {
                Text("Delete")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WordBankScreenPreview() {
    LearnLeafTheme {
        WordBankScreen(
            words = listOf(Word(1, "library", "a place to borrow books")),
            onAddClicked = {},
            onDeleteClicked = {}
        )
    }
}
