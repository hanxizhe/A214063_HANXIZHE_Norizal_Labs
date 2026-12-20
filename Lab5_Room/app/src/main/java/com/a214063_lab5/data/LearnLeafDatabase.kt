package com.a214063_lab5.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Lab 5 – ROOM DATABASE: lists the tables (entities) and gives access to the DAO.
// version = 1: change it if you ever change the Word table.
@Database(entities = [Word::class], version = 1, exportSchema = false)
abstract class LearnLeafDatabase : RoomDatabase() {

    // Room writes the code for this function for us
    abstract fun wordDao(): WordDao

    companion object {
        // @Volatile: every thread always sees the newest value of Instance
        @Volatile
        private var Instance: LearnLeafDatabase? = null

        // SINGLETON: the whole app shares ONE database object (opening a database is expensive)
        fun getDatabase(context: Context): LearnLeafDatabase {
            // already created? return it. Otherwise build it, one thread at a time (synchronized)
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, LearnLeafDatabase::class.java, "learnleaf_database")
                    // if the version number changes, delete the old table and start again
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
