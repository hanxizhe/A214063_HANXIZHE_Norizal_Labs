package com.a214063_lab5.data

import android.content.Context

// Lab 5 – APP CONTAINER (dependency injection): builds the repository ONCE for the whole app.
interface AppContainer {
    val wordsRepository: WordsRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    // "by lazy" = the database is only opened the first time someone needs the repository
    override val wordsRepository: WordsRepository by lazy {
        OfflineWordsRepository(LearnLeafDatabase.getDatabase(context).wordDao())
    }
}
