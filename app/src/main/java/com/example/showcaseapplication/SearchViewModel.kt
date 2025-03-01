package com.example.showcaseapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.showcaseapplication.datastore.ProtoDataStoreManager
import com.example.showcaseapplication.datastore.MetadataDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class SearchViewModel(application: Application) : AndroidViewModel(application) {
    private val dataStore =
        MetadataDataStore(ProtoDataStoreManager.getInstance(application.applicationContext))

    val metadata: Flow<DeviceMetadata> = dataStore.getMetadata()

    fun saveTimeStamp() {
        viewModelScope.launch {
            dataStore.saveMetadata()
        }
    }

}
