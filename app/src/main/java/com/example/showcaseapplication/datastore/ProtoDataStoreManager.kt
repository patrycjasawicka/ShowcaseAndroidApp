package com.example.showcaseapplication.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.example.showcaseapplication.DeviceMetadata

object ProtoDataStoreManager {

    private const val FILENAME = "device_metadata.pb"

    private val Context.dataStore: DataStore<DeviceMetadata> by dataStore(
        fileName = FILENAME,
        serializer = DeviceMetadataSerializer
    )

    fun getInstance(context: Context): DataStore<DeviceMetadata> {
        return context.dataStore
    }
}