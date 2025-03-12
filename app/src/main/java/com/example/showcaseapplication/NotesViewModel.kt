package com.example.showcaseapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.showcaseapplication.database.AppDatabase
import com.example.showcaseapplication.database.entities.CategoryEntity
import com.example.showcaseapplication.database.entities.CategoryWithNotes
import com.example.showcaseapplication.database.entities.NoteEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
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

    val categories: StateFlow<List<CategoryEntity>> = db.categoryDao().getAll()
        .flowOn(Dispatchers.IO)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(3000),
            initialValue = emptyList()
        )

    private val _selectedCategory: MutableSharedFlow<Int?> = MutableSharedFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    // TODO: Zmień typ obiektu
    val categoriesWithNotes: StateFlow<List<NoteEntity>?> = _selectedCategory
        .filterNotNull()
        .flatMapLatest {
            // TODO: Zmień wywoływaną funkcję
            db.notesDao().getAll()
        }.flowOn(Dispatchers.IO)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(3000),
            initialValue = null
        )


    fun addNote(text: String, icon: Int, categoryId: Int) {
        val timestamp = SimpleDateFormat("HH:mm:ss dd/MM/yyyy", Locale.getDefault()).format(Date())
        viewModelScope.launch(Dispatchers.IO) {
            db.notesDao().insertNote(
                NoteEntity(
                    timestamp = timestamp,
                    text = text,
                    icon = icon,
                    categoryId = categoryId
                )
            )
        }
    }

    fun addCategory(name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            db.categoryDao().insertCategory(CategoryEntity(name = name))
        }
    }

    fun selectCategory(categoryId: Int) {
        viewModelScope.launch {
            _selectedCategory.emit(categoryId)
        }
    }

    companion object {
        const val DATABASE_NAME = "database-name"
    }
}
