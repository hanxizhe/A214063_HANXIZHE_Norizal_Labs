package com.a214063_lab5.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.a214063_lab5.LearnLeafApplication

// Lab 5: the ViewModel now needs a repository in its constructor, so Android can no longer
// create it by itself. This Factory tells Android HOW to build the ViewModel.
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            LearnLeafViewModel(learnLeafApplication().container.wordsRepository)
        }
    }
}

// Helper: finds our LearnLeafApplication object, so we can reach its container
fun CreationExtras.learnLeafApplication(): LearnLeafApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as LearnLeafApplication)
