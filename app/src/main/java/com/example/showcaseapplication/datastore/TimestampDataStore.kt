package com.example.showcaseapplication.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import java.time.ZonedDateTime

class TimestampDataStore(private val dataStore: DataStore<Preferences>) {
    suspend fun saveTimeStamp() {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey(LAUNCH_TIME_KEY)] = ZonedDateTime.now().toString()
        }
    }

    // TODO: Dodaj funkcję, która będzie zwracać dane zapisane w datastorze

    companion object {
        const val LAUNCH_TIME_KEY = "launch_time"
    }
}
