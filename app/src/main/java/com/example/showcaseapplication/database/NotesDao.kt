package com.example.showcaseapplication.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {
    @Query("SELECT * FROM noteentity")
    fun getAll(): Flow<List<NoteEntity>>


    @Insert
    fun insert(vararg users: NoteEntity)
}