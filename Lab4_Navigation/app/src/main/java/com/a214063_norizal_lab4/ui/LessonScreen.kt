package com.a214063_norizal_lab4.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.a214063_norizal_lab4.data.DataSource
import com.a214063_norizal_lab4.ui.theme.LearnLeafTheme

// SCREEN 3 – Lesson: answer the questions one by one.
// Which question is showing and the score are kept in the ViewModel,
// so rotating the phone does NOT restart the lesson.
@Composable
fun LessonScreen(
    uiState: LearnerUiState,
    onOptionSelected: (Int) -> Unit,
    onCheckClicked: () -> Unit,
    onNextClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lesson = uiState.currentLesson ?: return
    val question = lesson.questions[uiState.questionIndex]
    val isLastQuestion = uiState.questionIndex == lesson.questions.lastIndex
    val answeredCount = uiState.questionIndex + if (uiState.isAnswerChecked) 1 else 0
    val progress by animateFloatAsState(
        targetValue = answeredCount.toFloat() / lesson.questions.size,
        label = "lesson progress"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(CircleShape)
        )
        Text(
            text = "${lesson.emoji} ${lesson.title} · Question ${uiState.questionIndex + 1} of ${lesson.questions.size}",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = question.prompt, style = MaterialTheme.typography.headlineSmall)

        question.options.forEachIndexed { index, option ->
            OptionCard(
                text = option,
                isSelected = uiState.selectedOption == index,
                isCorrectAnswer = index == question.answerIndex,
                isAnswerChecked = uiState.isAnswerChecked,
                onClick = { onOptionSelected(index) }
            )
        }

        // Feedback slides in after "Check"
        AnimatedVisibility(visible = uiState.isAnswerChecked) {
            val correct = uiState.selectedOption == question.answerIndex
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (correct) MaterialTheme.colorScheme.tertiaryContainer
                    else MaterialTheme.colorScheme.errorContainer,
                    contentColor = if (correct) MaterialTheme.colorScheme.onTertiaryContainer
                    else MaterialTheme.colorScheme.onErrorContainer
                )
            ) {
                Text(
                    text = if (correct) "Great job! 🎉"
                    else "Correct answer: ${question.options[question.answerIndex]}",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        Button(
            onClick = if (uiState.isAnswerChecked) onNextClicked else onCheckClicked,
            enabled = uiState.selectedOption != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                when {
                    !uiState.isAnswerChecked -> "Check"
                    isLastQuestion -> "Finish lesson"
                    else -> "Next question"
                }
            )
        }
    }
}

// One answer option. Colours come from the theme roles:
// selected = primary, correct = tertiary, wrong = error
@Composable
fun OptionCard(
    text: String,
    isSelected: Boolean,
    isCorrectAnswer: Boolean,
    isAnswerChecked: Boolean,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val containerColor: Color
    val borderColor: Color
    when {
        isAnswerChecked && isCorrectAnswer -> {
            containerColor = colors.tertiaryContainer; borderColor = colors.tertiary
        }
        isAnswerChecked && isSelected -> {
            containerColor = colors.errorContainer; borderColor = colors.error
        }
        isSelected -> {
            containerColor = colors.primaryContainer; borderColor = colors.primary
        }
        else -> {
            containerColor = colors.surfaceContainerLow; borderColor = colors.outlineVariant
        }
    }
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = colors.onSurface
        ),
        border = BorderStroke(2.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            if (isAnswerChecked && isCorrectAnswer) Text("✓", color = colors.tertiary)
            if (isAnswerChecked && isSelected && !isCorrectAnswer) Text("✗", color = colors.error)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LessonScreenPreview() {
    LearnLeafTheme {
        LessonScreen(
            uiState = LearnerUiState(currentLesson = DataSource.lessons[0], selectedOption = 1),
            onOptionSelected = {},
            onCheckClicked = {},
            onNextClicked = {}
        )
    }
}
