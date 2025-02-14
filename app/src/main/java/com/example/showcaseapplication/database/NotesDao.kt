package com.example.showcaseapplication.database

import androidx.room.Dao
import androidx.room.Insert

@Dao
interface NotesDao {
    // TODO: Dodaj funkcję, która będzie pobierała dane o notatkach z bazy

    @Insert
    fun insert(vararg users: NoteEntity)
}