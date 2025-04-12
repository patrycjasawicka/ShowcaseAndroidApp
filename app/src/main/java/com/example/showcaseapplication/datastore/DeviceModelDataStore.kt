package com.example.showcaseapplication.datastore

import android.os.Build
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class DeviceModelDataStore @Inject constructor(private val dataStore: DataStore<Preferences>) {
    suspend fun saveDeviceModel() {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey(DEVICE_MODEL_KEY)] = Build.MODEL.toString()
        }
    }

    fun getDeviceModel(): Flow<String> =
        dataStore.data.map { preferences ->
            preferences[stringPreferencesKey(DEVICE_MODEL_KEY)].orEmpty()
        }

    companion object {
        const val DEVICE_MODEL_KEY = "key"
    }
}