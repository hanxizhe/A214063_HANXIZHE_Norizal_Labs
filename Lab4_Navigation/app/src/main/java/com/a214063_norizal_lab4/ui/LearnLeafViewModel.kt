package com.a214063_norizal_lab4.ui

import androidx.lifecycle.ViewModel
import com.a214063_norizal_lab4.data.Lesson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Lab 4 Task 2 (ViewModel): the single source of truth for the whole app.
// Screens READ uiState and CALL these functions; they never change the data themselves.
class LearnLeafViewModel : ViewModel() {

    // private + mutable: only the ViewModel can change it
    private val _uiState = MutableStateFlow(LearnerUiState())
    // public + read-only: screens can only observe it
    val uiState: StateFlow<LearnerUiState> = _uiState.asStateFlow()

    // ---- Welcome screen ----
    fun updateName(newName: String) {
        _uiState.update { it.copy(name = newName) }
    }

    fun setDailyGoal(goal: Int) {
        _uiState.update { it.copy(dailyGoal = goal) }
    }

    // ---- Home screen ----
    fun startLesson(lesson: Lesson) {
        _uiState.update {
            it.copy(
                currentLesson = lesson,
                questionIndex = 0,
                selectedOption = null,
                isAnswerChecked = false,
                correctAnswers = 0
            )
        }
    }

    // ---- Lesson screen ----
    fun selectOption(index: Int) {
        // after "Check" the answer is locked
        if (!_uiState.value.isAnswerChecked) {
            _uiState.update { it.copy(selectedOption = index) }
        }
    }

    fun checkAnswer() {
        val state = _uiState.value
        val question = state.currentLesson?.questions?.get(state.questionIndex) ?: return
        val isCorrect = state.selectedOption == question.answerIndex
        _uiState.update {
            it.copy(
                isAnswerChecked = true,
                correctAnswers = if (isCorrect) it.correctAnswers + 1 else it.correctAnswers
            )
        }
    }

    /** Goes to the next question. Returns true when the lesson is finished. */
    fun nextQuestion(): Boolean {
        val state = _uiState.value
        val lesson = state.currentLesson ?: return true
        val isLastQuestion = state.questionIndex == lesson.questions.lastIndex
        if (isLastQuestion) {
            finishLesson(lesson)
        } else {
            _uiState.update {
                it.copy(
                    questionIndex = it.questionIndex + 1,
                    selectedOption = null,
                    isAnswerChecked = false
                )
            }
        }
        return isLastQuestion
    }

    private fun finishLesson(lesson: Lesson) {
        _uiState.update {
            // XP depends on the score: 3/3 correct = full XP
            val earned = lesson.xp * it.correctAnswers / lesson.questions.size
            val goalJustReached = it.totalXp < it.dailyGoal && it.totalXp + earned >= it.dailyGoal
            it.copy(
                totalXp = it.totalXp + earned,
                lastXpEarned = earned,
                streak = if (goalJustReached) it.streak + 1 else it.streak,
                completedLessonIds = it.completedLessonIds + lesson.id
            )
        }
    }
}
