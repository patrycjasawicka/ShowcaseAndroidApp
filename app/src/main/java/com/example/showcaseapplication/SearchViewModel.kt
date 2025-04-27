package com.example.showcaseapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.showcaseapplication.datastore.DeviceModelDataStore
import com.example.showcaseapplication.datastore.TimestampDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val timestampDataStore: TimestampDataStore,
    private val deviceModelDataStore: DeviceModelDataStore
) : ViewModel() {
    fun getCurrentTimestampFlow() = timestampDataStore.getTimestamp()
    fun getCurrentDeviceModelFlow() = deviceModelDataStore.getDeviceModel()

    fun saveData() {
        viewModelScope.launch {
            timestampDataStore.saveTimeStamp()
            deviceModelDataStore.saveDeviceModel()
        }
    }
}
