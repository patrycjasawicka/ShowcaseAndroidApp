package com.example.showcaseapplication.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    val timestamp: String,
    val text: String,
    val icon: Int,
    // TODO: Dodaj nowe pole color:Long
)