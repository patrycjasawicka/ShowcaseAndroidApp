package com.example.showcaseapplication.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [NoteEntity::class, CategoryEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun notesDao(): NotesDao
    abstract fun categoryDao(): CategoryDao
}