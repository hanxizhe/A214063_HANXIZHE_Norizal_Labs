package com.a214063_norizal_lab4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.a214063_norizal_lab4.data.DataSource
import com.a214063_norizal_lab4.ui.theme.LearnLeafTheme

// SCREEN 4 – Result: reads the SAME ViewModel data that the Welcome and Lesson screens wrote
// (name from screen 1, score from screen 3) – this is how data is shared between screens.
@Composable
fun ResultScreen(
    uiState: LearnerUiState,
    onContinueClicked: () -> Unit,
    onShareClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lesson = uiState.currentLesson ?: return
    val total = lesson.questions.size
    val summary = "${uiState.name.trim()} finished \"${lesson.title}\" on LearnLeaf: " +
        "${uiState.correctAnswers}/$total correct, +${uiState.lastXpEarned} XP, " +
        "${uiState.streak}-day streak 🔥"

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = if (uiState.correctAnswers == total) "🏆" else "🎉", fontSize = 72.sp)
        Text(
            text = "Lesson complete!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Well done, ${uiState.name.trim()}! You finished ${lesson.emoji} ${lesson.title}.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard("Score", "${uiState.correctAnswers}/$total", Modifier.weight(1f))
            StatCard("XP earned", "+${uiState.lastXpEarned}", Modifier.weight(1f))
            StatCard("Streak", "🔥 ${uiState.streak}", Modifier.weight(1f))
        }

        Text(
            text = if (uiState.totalXp >= uiState.dailyGoal) "Daily goal reached! 🎯"
            else "Daily goal: ${uiState.totalXp} / ${uiState.dailyGoal} XP",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.tertiary
        )

        Button(onClick = onContinueClicked, modifier = Modifier.fillMaxWidth()) {
            Text("Continue learning")
        }
        // Like the Cupcake codelab: send data to another app with an Intent
        OutlinedButton(onClick = { onShareClicked(summary) }, modifier = Modifier.fillMaxWidth()) {
            Text("Share my progress")
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, style = MaterialTheme.typography.labelMedium)
            Text(text = value, style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    LearnLeafTheme {
        ResultScreen(
            uiState = LearnerUiState(
                name = "Hanxizhe", currentLesson = DataSource.lessons[0],
                correctAnswers = 3, lastXpEarned = 10, totalXp = 10
            ),
            onContinueClicked = {},
            onShareClicked = {}
        )
    }
}
