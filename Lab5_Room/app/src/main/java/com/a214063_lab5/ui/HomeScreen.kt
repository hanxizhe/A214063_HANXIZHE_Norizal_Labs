package com.a214063_lab5.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.a214063_lab5.data.DataSource
import com.a214063_lab5.data.Lesson
import com.a214063_lab5.data.LessonStatus
import com.a214063_lab5.data.Word
import com.a214063_lab5.ui.theme.LearnLeafTheme

// SCREEN 2 – Home: daily goal + the Lab 3 lesson cards.
// Lesson status now comes from the ViewModel (completedLessonIds) instead of being fixed.
@Composable
fun HomeScreen(
    uiState: LearnerUiState,
    words: List<Word>,               // Lab 5: saved words from Room
    lessons: List<Lesson>,
    onStartLesson: (Lesson) -> Unit,
    onOpenWordBank: () -> Unit,
    modifier: Modifier = Modifier
) {
    // The first lesson that is not finished yet is the "current" one
    val nextLessonId = lessons.firstOrNull { it.id !in uiState.completedLessonIds }?.id

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            DailyGoalCard(name = uiState.name, totalXp = uiState.totalXp, dailyGoal = uiState.dailyGoal)
        }
        item {
            WordBankCard(words = words, onClick = onOpenWordBank)
        }
        item {
            UnitBanner(done = uiState.completedLessonIds.size, total = lessons.size)
        }
        items(lessons, key = { it.id }) { lesson ->
            val status = when {
                lesson.id in uiState.completedLessonIds -> LessonStatus.DONE
                lesson.id == nextLessonId -> LessonStatus.CURRENT
                else -> LessonStatus.LOCKED
            }
            LessonCard(
                lesson = lesson,
                status = status,
                onStartClick = { onStartLesson(lesson) }
            )
        }
    }
}

@Composable
fun DailyGoalCard(name: String, totalXp: Int, dailyGoal: Int) {
    // the bar slides to the new value instead of jumping
    val progress by animateFloatAsState(
        targetValue = (totalXp.toFloat() / dailyGoal).coerceIn(0f, 1f),
        label = "daily goal progress"
    )
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Hi, ${name.trim()} 👋", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (totalXp >= dailyGoal) "Daily goal reached! 🎯" else "Daily goal: $totalXp / $dailyGoal XP",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.tertiary,
                trackColor = MaterialTheme.colorScheme.tertiaryContainer
            )
        }
    }
}

// Project 1: shortcut to the Word Bank. It also shows the newest word,
// proving that data ADDED on the Add Word screen is visible on this screen too.
@Composable
fun WordBankCard(words: List<Word>, onClick: () -> Unit) {
    OutlinedCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "📒", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "My Word Bank · ${words.size} words", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = words.lastOrNull()?.let { "Latest: ${it.text} – ${it.meaning}" }
                        ?: "Save new words from your lessons",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(text = "›", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun UnitBanner(done: Int, total: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "SECTION 1, UNIT 1",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.inversePrimary
            )
            Text(text = "Learn the Basics", style = MaterialTheme.typography.headlineMedium)
            Text(text = "$done of $total lessons completed", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// Lab 3 expandable card, now with a working "Start" button
@Composable
fun LessonCard(
    lesson: Lesson,
    status: LessonStatus,
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }   // UI-only state: stays inside the card
    val cardColor by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.primaryContainer
        else MaterialTheme.colorScheme.surfaceContainerLow,
        label = "card colour"
    )
    val arrowRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "arrow rotation"
    )

    Card(
        onClick = { expanded = !expanded },
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = cardColor,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LessonNode(status = status)
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "${lesson.emoji}  ${lesson.title}", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = status.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = "▼",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .rotate(arrowRotation),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            if (expanded) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = lesson.description, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "+${lesson.xp} XP · ${lesson.questions.size} questions",
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Button(
                            onClick = onStartClick,        // Lab 4: goes to the Lesson screen
                            enabled = status != LessonStatus.LOCKED
                        ) {
                            Text(
                                when (status) {
                                    LessonStatus.DONE -> "Practise again"
                                    LessonStatus.CURRENT -> "Start lesson"
                                    LessonStatus.LOCKED -> "Locked"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LessonNode(status: LessonStatus) {
    val (circleColor, symbolColor, symbol) = when (status) {
        LessonStatus.DONE -> Triple(
            MaterialTheme.colorScheme.tertiary, MaterialTheme.colorScheme.onTertiary, "✓"
        )
        LessonStatus.CURRENT -> Triple(
            MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary, "★"
        )
        LessonStatus.LOCKED -> Triple(
            MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant, "🔒"
        )
    }
    Box(
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .background(circleColor),
        contentAlignment = Alignment.Center
    ) {
        Text(text = symbol, color = symbolColor, style = MaterialTheme.typography.titleLarge)
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    LearnLeafTheme {
        HomeScreen(
            uiState = LearnerUiState(name = "Hanxizhe", totalXp = 10, completedLessonIds = setOf(1)),
            words = listOf(Word(1, "library", "a place to borrow books")),
            lessons = DataSource.lessons,
            onStartLesson = {},
            onOpenWordBank = {}
        )
    }
}
