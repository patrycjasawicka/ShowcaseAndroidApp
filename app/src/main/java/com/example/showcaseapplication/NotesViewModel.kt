package com.example.showcaseapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.showcaseapplication.database.AppDatabase
import com.example.showcaseapplication.database.NoteEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NotesViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application.applicationContext,
        AppDatabase::class.java, DATABASE_NAME
    ).build()

    val notes: StateFlow<List<NoteEntity>> = db.notesDao().getAll()
        .flowOn(Dispatchers.IO)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(3000),
            initialValue = emptyList()
        )

    // TODO: Wykorzystaj colorsProvider do przypisania koloru
    private val colorsProvider = ColorsProvider()

    fun addNote(text: String, icon: Int) {
        val timestamp = SimpleDateFormat("HH:mm:ss dd/MM/yyyy", Locale.getDefault()).format(Date())
        viewModelScope.launch(Dispatchers.IO) {
            db.notesDao().insert(NoteEntity(timestamp = timestamp, text = text, icon = icon))
        }
    }

    companion object {
        const val DATABASE_NAME = "database-name"
    }
}
