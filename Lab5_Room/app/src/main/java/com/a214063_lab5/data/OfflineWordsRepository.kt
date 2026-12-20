package com.a214063_lab5.data

import kotlinx.coroutines.flow.Flow

// Lab 5 – REPOSITORY (implementation). "Offline" = the data is saved on the phone (Room),
// not on the internet. Every function simply passes the work to the DAO.
class OfflineWordsRepository(private val wordDao: WordDao) : WordsRepository {

    override fun getAllWordsStream(): Flow<List<Word>> = wordDao.getAll()

    override suspend fun insertWord(word: Word) = wordDao.insert(word)

    override suspend fun updateWord(word: Word) = wordDao.update(word)

    override suspend fun deleteWord(word: Word) = wordDao.delete(word)
}
