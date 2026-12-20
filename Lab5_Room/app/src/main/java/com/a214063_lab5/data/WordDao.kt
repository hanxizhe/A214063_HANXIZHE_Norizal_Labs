package com.a214063_lab5.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// Lab 5 – DAO (Data Access Object): the list of database operations the app is allowed to do.
// We only write the function headers + annotations; Room (through KSP) generates the real SQL code.
@Dao
interface WordDao {

    // INSERT a new row. "suspend" = runs in a coroutine, so the UI never freezes.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(word: Word)

    // UPDATE the row that has the same id
    @Update
    suspend fun update(word: Word)

    // DELETE the row that has the same id
    @Delete
    suspend fun delete(word: Word)

    // READ all rows. Returns a Flow: whenever the table changes, Room sends the new list by itself.
    // No "suspend" here, because a Flow is already asynchronous.
    @Query("SELECT * FROM words ORDER BY id ASC")
    fun getAll(): Flow<List<Word>>
}
