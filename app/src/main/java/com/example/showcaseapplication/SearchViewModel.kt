package com.example.showcaseapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.showcaseapplication.datastore.PreferencesDataStoreManager
import com.example.showcaseapplication.datastore.TimestampDataStore
import kotlinx.coroutines.launch

class SearchViewModel(application: Application) : AndroidViewModel(application) {
    // TODO: Dodaj logikę pobierającą dane z datastora
    private val dataStore =
        TimestampDataStore(PreferencesDataStoreManager.getInstance(application.applicationContext))

    fun saveTimeStamp() {
        viewModelScope.launch {
            dataStore.saveTimeStamp()
        }
    }
}
