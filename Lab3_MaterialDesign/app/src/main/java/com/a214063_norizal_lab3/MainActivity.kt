package com.a214063_norizal_lab3

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.a214063_norizal_lab3.ui.theme.LearnLeafTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Lab 3: our own Material theme (ui/theme) instead of the plain MaterialTheme from Lab 2
            LearnLeafTheme {
                LearnLeafHome()
            }
        }
    }
}

// Scaffold = Material page layout: top bar + content + bottom bar
@Composable
fun LearnLeafHome() {
    // ---- LAB 2 STATE (kept) ----
    var name by remember { mutableStateOf("") }
    var greeting by remember { mutableStateOf("") }

    Scaffold(
        topBar = { LearnLeafTopBar() },
        bottomBar = { LearnLeafBottomBar() }
    ) { innerPadding ->
        // LazyColumn = scrollable list; only the visible cards are drawn
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                WelcomeCard(
                    name = name,
                    greeting = greeting,
                    onNameChange = { newText -> name = newText },
                    onStartClick = {
                        greeting = if (name.isBlank()) {
                            "Please type your name first 😅"
                        } else {
                            "Welcome back, ${name.trim()}! Keep your 12-day streak going 🔥"
                        }
                    }
                )
            }
            item {
                UnitBanner(
                    done = lessons.count { it.status == LessonStatus.DONE },
                    total = lessons.size
                )
            }
            // Lab 3 Task 2: every lesson is now a Material Card
            items(lessons) { lesson ->
                LessonCard(lesson = lesson)
            }
        }
    }
}

// Material TopAppBar: app title on the left, streak / gems / hearts on the right
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnLeafTopBar() {
    TopAppBar(
        title = {
            Text(
                text = "LearnLeaf",
                style = MaterialTheme.typography.headlineSmall,   // Serif headline from Type.kt
                color = MaterialTheme.colorScheme.primary
            )
        },
        actions = {
            StatText("🔥 12", MaterialTheme.colorScheme.tertiary)
            StatText("💎 340", MaterialTheme.colorScheme.primary)
            StatText("❤️ 5", MaterialTheme.colorScheme.error)
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    )
}

@Composable
fun StatText(text: String, color: Color) {
    Text(
        text = text,
        modifier = Modifier.padding(horizontal = 6.dp),
        style = MaterialTheme.typography.titleMedium,
        color = color
    )
}

// Lab 2 interactive part, now wrapped in an ElevatedCard (Card with a shadow)
@Composable
fun WelcomeCard(
    name: String,
    greeting: String,
    onNameChange: (String) -> Unit,
    onStartClick: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    ) {
        // animateContentSize: the card grows smoothly when the greeting appears
        Column(
            modifier = Modifier
                .animateContentSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Student: A214063",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    label = { Text("Your name") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(12.dp))
                // No hard-coded colour any more: Button uses colorScheme.primary automatically
                Button(
                    onClick = {
                        onStartClick()
                        focusManager.clearFocus()   // hide the keyboard
                    }
                ) {
                    Text("Start")
                }
            }
            if (greeting.isNotEmpty()) {
                Text(
                    text = greeting,
                    modifier = Modifier.padding(top = 12.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

// Unit banner: a Card filled with the primary colour + a progress bar
@Composable
fun UnitBanner(done: Int, total: Int) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,   // 24.dp corners from Shape.kt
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
            Text(
                text = "Learn the Basics",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { done.toFloat() / total },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.onPrimary,
                trackColor = MaterialTheme.colorScheme.inversePrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$done of $total lessons completed",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

// Lab 3 Task 3: a lesson Card that expands / collapses when tapped
@Composable
fun LessonCard(lesson: Lesson, modifier: Modifier = Modifier) {
    // Each card remembers by itself whether it is open
    var expanded by remember { mutableStateOf(false) }

    // Animation 1: background colour fades to primaryContainer when the card is open
    val cardColor by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.primaryContainer
        else MaterialTheme.colorScheme.surfaceContainerLow,
        label = "card colour"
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
                // Animation 2: the card's height changes smoothly, with a small bounce
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LessonNode(status = lesson.status)
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${lesson.emoji}  ${lesson.title}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = lesson.status.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ExpandArrow(expanded = expanded)
            }
            // Extra details only exist in the layout when the card is open
            if (expanded) {
                LessonDetails(lesson = lesson)
            }
        }
    }
}

// Circle on the left of each card: ✓ done (tertiary), ★ current (primary), 🔒 locked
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

// Animation 3: the arrow turns upside-down when the card opens
@Composable
fun ExpandArrow(expanded: Boolean) {
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "arrow rotation"
    )
    Text(
        text = "▼",
        modifier = Modifier
            .padding(start = 8.dp)
            .rotate(rotation),
        color = MaterialTheme.colorScheme.primary,
        style = MaterialTheme.typography.titleMedium
    )
}

// The part that appears when a card is expanded
@Composable
fun LessonDetails(lesson: Lesson) {
    Column(modifier = Modifier.padding(top = 12.dp)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = lesson.description, style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "+${lesson.xp} XP",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.tertiary
            )
            Button(
                onClick = { /* Lab 4: this button will open the lesson screen */ },
                enabled = lesson.status != LessonStatus.LOCKED
            ) {
                Text(
                    when (lesson.status) {
                        LessonStatus.DONE -> "Practise again"
                        LessonStatus.CURRENT -> "Start lesson"
                        LessonStatus.LOCKED -> "Locked"
                    }
                )
            }
        }
    }
}

// Material NavigationBar replaces the hand-made Row of tabs from Lab 2
@Composable
fun LearnLeafBottomBar() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("🏠" to "Learn", "🎯" to "Goals", "🏆" to "Ranks", "🛍️" to "Shop", "👤" to "Me")
    NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest) {
        tabs.forEachIndexed { index, (icon, label) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { selectedTab = index },
                icon = { Text(text = icon, fontSize = 20.sp) },
                label = { Text(text = label) }
            )
        }
    }
}

// Two previews: check the theme in light AND dark mode
@Preview(showBackground = true, name = "Light")
@Composable
fun LearnLeafLightPreview() {
    LearnLeafTheme(darkTheme = false) { LearnLeafHome() }
}

@Preview(showBackground = true, name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun LearnLeafDarkPreview() {
    LearnLeafTheme(darkTheme = true) { LearnLeafHome() }
}
