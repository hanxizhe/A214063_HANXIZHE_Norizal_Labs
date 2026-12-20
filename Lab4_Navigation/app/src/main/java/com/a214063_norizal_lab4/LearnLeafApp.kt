package com.a214063_norizal_lab4

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.a214063_norizal_lab4.data.DataSource
import com.a214063_norizal_lab4.ui.HomeScreen
import com.a214063_norizal_lab4.ui.LearnLeafViewModel
import com.a214063_norizal_lab4.ui.LessonScreen
import com.a214063_norizal_lab4.ui.ResultScreen
import com.a214063_norizal_lab4.ui.WelcomeScreen

// Lab 4 Task 1: the 4 screens = 4 routes. The enum name is used as the route string.
enum class LearnLeafScreen(val title: String) {
    Welcome("LearnLeaf"),
    Home("Learn"),
    Lesson("Lesson"),
    Result("Results")
}

// Top bar shared by all screens: title + back arrow + streak / XP
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnLeafAppBar(
    currentScreen: LearnLeafScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    streak: Int,
    totalXp: Int,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(text = currentScreen.title, style = MaterialTheme.typography.headlineSmall) },
        modifier = modifier,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        navigationIcon = {
            // only show "back" when there is a screen behind this one
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Text(text = "←", style = MaterialTheme.typography.titleLarge)
                }
            }
        },
        actions = {
            Text(
                text = "🔥 $streak",
                modifier = Modifier.padding(horizontal = 6.dp),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = "💎 $totalXp XP",
                modifier = Modifier.padding(end = 12.dp),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    )
}

@Composable
fun LearnLeafApp(
    viewModel: LearnLeafViewModel = viewModel(),                  // ONE ViewModel for all screens
    navController: NavHostController = rememberNavController()     // controls which screen is shown
) {
    // Which screen is on top of the back stack right now?
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = LearnLeafScreen.valueOf(
        backStackEntry?.destination?.route ?: LearnLeafScreen.Welcome.name
    )
    // Observe the ViewModel: when uiState changes, the screens recompose
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            LearnLeafAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() },
                streak = uiState.streak,
                totalXp = uiState.totalXp
            )
        }
    ) { innerPadding ->
        // NavHost = the "map" of the app: route -> screen
        NavHost(
            navController = navController,
            startDestination = LearnLeafScreen.Welcome.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = LearnLeafScreen.Welcome.name) {
                WelcomeScreen(
                    name = uiState.name,
                    dailyGoal = uiState.dailyGoal,
                    onNameChange = { viewModel.updateName(it) },
                    onGoalSelected = { viewModel.setDailyGoal(it) },
                    onContinueClicked = { navController.navigate(LearnLeafScreen.Home.name) }
                )
            }
            composable(route = LearnLeafScreen.Home.name) {
                HomeScreen(
                    uiState = uiState,
                    lessons = DataSource.lessons,
                    onStartLesson = { lesson ->
                        viewModel.startLesson(lesson)                        // 1. save the chosen lesson
                        navController.navigate(LearnLeafScreen.Lesson.name)  // 2. open the Lesson screen
                    }
                )
            }
            composable(route = LearnLeafScreen.Lesson.name) {
                LessonScreen(
                    uiState = uiState,
                    onOptionSelected = { viewModel.selectOption(it) },
                    onCheckClicked = { viewModel.checkAnswer() },
                    onNextClicked = {
                        val finished = viewModel.nextQuestion()
                        if (finished) {
                            navController.navigate(LearnLeafScreen.Result.name) {
                                // remove the Lesson screen, so "back" from Result goes to Home
                                popUpTo(LearnLeafScreen.Home.name)
                            }
                        }
                    }
                )
            }
            composable(route = LearnLeafScreen.Result.name) {
                ResultScreen(
                    uiState = uiState,
                    onContinueClicked = {
                        navController.popBackStack(LearnLeafScreen.Home.name, inclusive = false)
                    },
                    onShareClicked = { summary -> shareProgress(context, summary) }
                )
            }
        }
    }
}

// Implicit Intent: Android shows a list of apps (WhatsApp, Gmail, ...) that can receive text
private fun shareProgress(context: Context, summary: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "My LearnLeaf progress")
        putExtra(Intent.EXTRA_TEXT, summary)
    }
    context.startActivity(Intent.createChooser(intent, "Share your progress"))
}
