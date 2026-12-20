package com.a214063_lab5.ui

import com.a214063_lab5.data.Lesson

// Lab 4 Task 2 (Data Class): ONE object holds everything the screens show.
// The ViewModel owns it, so it is shared by all screens and survives screen rotation.
data class LearnerUiState(
    val name: String = "",                        // typed on the Welcome screen
    val dailyGoal: Int = 20,                      // XP per day, chosen on the Welcome screen
    val totalXp: Int = 0,                         // XP earned today
    val streak: Int = 12,                         // day streak (the 12 from Lab 2)
    val completedLessonIds: Set<Int> = emptySet(),
    val currentLesson: Lesson? = null,            // lesson opened from the Home screen
    val questionIndex: Int = 0,                   // which question of that lesson is showing
    val selectedOption: Int? = null,              // option the learner tapped (null = none yet)
    val isAnswerChecked: Boolean = false,         // true after pressing "Check"
    val correctAnswers: Int = 0,                  // score in the current lesson
    val lastXpEarned: Int = 0,                    // XP given when the lesson finished
    // ---- Word Bank form (the saved words themselves now live in Room, see LearnLeafViewModel.words) ----
    val draftWord: String = "",                   // typed on the Add Word screen
    val draftMeaning: String = ""                 // typed on the Add Word screen
)
