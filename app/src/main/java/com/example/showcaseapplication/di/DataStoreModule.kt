package com.example.showcaseapplication.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.showcaseapplication.datastore.PreferencesDataStoreManager
import com.example.showcaseapplication.datastore.TimestampDataStore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    private const val DATASTORE_NAME = "dataStore"
    private val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        context.dataStore

    @Provides
    @Singleton
    fun provideTimestampDataStore(dataStore: DataStore<Preferences>): TimestampDataStore =
        TimestampDataStore(dataStore)
}
