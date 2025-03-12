package com.example.showcaseapplication.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.showcaseapplication.database.entities.CategoryEntity
import com.example.showcaseapplication.database.entities.NoteEntity

@Database(entities = [NoteEntity::class, CategoryEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun notesDao(): NotesDao
    abstract fun categoryDao(): CategoryDao
}