package com.a214063_lab5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.a214063_lab5.data.Lesson
import com.a214063_lab5.data.Word
import com.a214063_lab5.data.WordsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Lab 4 Task 2 (ViewModel): the single source of truth for the whole app.
// Screens READ uiState and CALL these functions; they never change the data themselves.
// Lab 5: the ViewModel receives the repository (given by AppViewModelProvider.Factory).
class LearnLeafViewModel(private val wordsRepository: WordsRepository) : ViewModel() {

    // private + mutable: only the ViewModel can change it
    private val _uiState = MutableStateFlow(LearnerUiState())
    // public + read-only: screens can only observe it
    val uiState: StateFlow<LearnerUiState> = _uiState.asStateFlow()

    // Lab 5: the Word Bank now comes from Room (it survives closing the app).
    // getAllWordsStream() is a Flow from the DAO; stateIn() turns it into a StateFlow
    // that the screens collect, just like uiState.
    val words: StateFlow<List<Word>> = wordsRepository.getAllWordsStream()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = emptyList()
        )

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

    // ---- Project 1: Add Word screen ----
    fun updateDraftWord(text: String) {
        _uiState.update { it.copy(draftWord = text) }
    }

    fun updateDraftMeaning(text: String) {
        _uiState.update { it.copy(draftMeaning = text) }
    }

    /** Lab 5 – ADD: saves the typed word into the Room database, then clears the form. */
    fun addWord() {
        val state = _uiState.value
        if (state.draftWord.isBlank() || state.draftMeaning.isBlank()) return
        val newWord = Word(
            text = state.draftWord.trim(),          // id is not given: Room auto-generates it
            meaning = state.draftMeaning.trim()
        )
        // insert is a suspend function, so it must run inside a coroutine
        viewModelScope.launch {
            wordsRepository.insertWord(newWord)
        }
        _uiState.update { it.copy(draftWord = "", draftMeaning = "") }
        // No need to update a list here: Room's Flow sends the new list to "words" by itself
    }

    // ---- Lab 5: Word Bank screen ----
    fun deleteWord(word: Word) {
        viewModelScope.launch {
            wordsRepository.deleteWord(word)
        }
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
