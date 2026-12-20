package com.a214063_lab5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Lab 5 – ENTITY: one Word = one ROW in the "words" table of the Room database.
// Each property below = one COLUMN. Room creates the table from this class.
@Entity(tableName = "words")
data class Word(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,      // primary key: Room gives each new word the next number (1, 2, 3 ...)
    val text: String,     // the English word, e.g. "library"
    val meaning: String   // what it means, in the learner's own words
)
