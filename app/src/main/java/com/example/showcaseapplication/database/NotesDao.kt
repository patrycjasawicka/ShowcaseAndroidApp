package com.example.showcaseapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.showcaseapplication.database.entities.CategoryWithNotes
import com.example.showcaseapplication.database.entities.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {
    @Query("SELECT * FROM noteentity")
    fun getAll(): Flow<List<NoteEntity>>

    @Insert
    fun insertNote(vararg notes: NoteEntity)

    // TODO: Pobierz obiekt CategoryWithNotes na podstawie categoryId
}