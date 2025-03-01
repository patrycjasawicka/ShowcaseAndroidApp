package com.example.showcaseapplication.datastore

import android.os.Build
import androidx.datastore.core.DataStore
import com.example.showcaseapplication.DeviceMetadata
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.ZonedDateTime

class MetadataDataStore(private val dataStore: DataStore<DeviceMetadata>) {
    suspend fun saveMetadata() {
        val timestamp = ZonedDateTime.now().toString()
        val deviceModel = Build.MODEL
        val androidVersion = Build.VERSION.RELEASE

        // TODO: Zapisz powyższe dane w datastorze
    }

    fun getMetadata(): Flow<DeviceMetadata> {
        return dataStore.data.map { it }
    }
}
