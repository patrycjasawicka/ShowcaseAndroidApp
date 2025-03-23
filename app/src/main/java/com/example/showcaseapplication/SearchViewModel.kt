package com.example.showcaseapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.showcaseapplication.datastore.PreferencesDataStoreManager
import com.example.showcaseapplication.datastore.TimestampDataStore
import kotlinx.coroutines.launch

// TODO: Wykorzystaj bibliotekę Hilt do wstrzyknięcia klasy dataStore
class SearchViewModel (
    application: Application,
) : AndroidViewModel(application) {
    private val dataStore =
        TimestampDataStore(PreferencesDataStoreManager.getInstance(application.applicationContext))

    val currentTimestampFlow = dataStore.getTimestamp()

    fun saveTimeStamp() {
        viewModelScope.launch {
            dataStore.saveTimeStamp()
        }
    }
}
