package com.a214063_lab5.data

import kotlinx.coroutines.flow.Flow

// Lab 5 – REPOSITORY (interface): the only "door" between the ViewModel and the data.
// The ViewModel calls these functions and does not need to know the data comes from Room.
interface WordsRepository {
    fun getAllWordsStream(): Flow<List<Word>>
    suspend fun insertWord(word: Word)
    suspend fun updateWord(word: Word)
    suspend fun deleteWord(word: Word)
}
