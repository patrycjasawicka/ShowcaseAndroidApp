package com.example.showcaseapplication.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStoreFile
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    private const val TIMESTAMP_DATASTORE_NAME = "timestamp_dataStore.preferences_pb"

    @Provides
    @Singleton
    fun provideTimeStampDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        PreferenceDataStoreFactory.create {
            context.dataStoreFile(TIMESTAMP_DATASTORE_NAME)
        }

    // TODO: Dodaj funkcję provide dla DataStora, który będzie wykorzystany w DeviceModelDataStore
    // Poszukaj w jaki sposób dostarczyć dwa różne obiekty tego samego typu
}
