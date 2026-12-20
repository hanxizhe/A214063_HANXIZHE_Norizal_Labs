package com.a214063_lab5

import android.app.Application
import com.a214063_lab5.data.AppContainer
import com.a214063_lab5.data.AppDataContainer

// Lab 5: this class starts BEFORE MainActivity and lives as long as the app.
// It owns the AppContainer, so every screen uses the same repository and database.
// It is registered in AndroidManifest.xml with android:name=".LearnLeafApplication".
class LearnLeafApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
