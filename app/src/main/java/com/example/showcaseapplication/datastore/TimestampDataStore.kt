package com.example.showcaseapplication.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.ZonedDateTime
import javax.inject.Inject

class TimestampDataStore @Inject constructor(private val dataStore: DataStore<Preferences>) {
    suspend fun saveTimeStamp() {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey(LAUNCH_TIME_KEY)] = ZonedDateTime.now().toString()
        }
    }

    fun getTimestamp(): Flow<String> =
        dataStore.data.map { preferences ->
            preferences[stringPreferencesKey(LAUNCH_TIME_KEY)].orEmpty()
        }

    companion object {
        const val LAUNCH_TIME_KEY = "launch_time"
    }
}
