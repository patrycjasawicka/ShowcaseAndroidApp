package com.example.showcaseapplication.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

object PreferencesDataStoreManager {

    private const val DATASTORE_NAME = "dataStore"

    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = DATASTORE_NAME)

    fun getInstance(context: Context): DataStore<Preferences> {
        return context.dataStore
    }
}