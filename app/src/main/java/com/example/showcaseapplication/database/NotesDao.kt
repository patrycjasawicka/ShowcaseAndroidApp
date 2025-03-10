package com.example.showcaseapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {
    @Query("SELECT * FROM noteentity")
    fun getAll(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM CategoryEntity WHERE categoryId = :categoryId")
    fun getCategoryWithNotes(categoryId: Int): Flow<CategoryWithNotes>

    @Insert
    fun insertNote(vararg notes: NoteEntity)
}