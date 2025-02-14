package com.example.showcaseapplication.database

import androidx.room.Database
import androidx.room.RoomDatabase

// TODO: Zadanie 1: Dodaj automatyczną migrację dla nowszej wersji tabeli
// TODO: Zadanie 2: Dodaj manualną migrację, która ustawi kolor wykorzystując colorsProvider
@Database(
    entities = [NoteEntity::class],
    version = 1,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun notesDao(): NotesDao
}