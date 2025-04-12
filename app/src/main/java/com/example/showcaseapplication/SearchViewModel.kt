package com.example.showcaseapplication

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.showcaseapplication.datastore.DeviceModelDataStore
import com.example.showcaseapplication.datastore.TimestampDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    application: Application,
    private val timestampDataStore: TimestampDataStore,
    private val deviceModelDataStore: DeviceModelDataStore
) : AndroidViewModel(application) {
    val currentTimestampFlow = timestampDataStore.getTimestamp()
    val currentDeviceModelFlow = deviceModelDataStore.getDeviceModel()

    fun saveData() {
        viewModelScope.launch {
            timestampDataStore.saveTimeStamp()
            deviceModelDataStore.saveDeviceModel()
        }
    }
}
