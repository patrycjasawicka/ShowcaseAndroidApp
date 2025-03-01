package com.example.showcaseapplication.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.showcaseapplication.DeviceMetadata
import com.example.showcaseapplication.SearchViewModel

@Composable
fun AppContent(viewModel: SearchViewModel) {

    val metadata by viewModel.metadata.collectAsState(DeviceMetadata.getDefaultInstance())
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Timestamp: ${metadata.timestamp}",
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Device model: ${metadata.deviceModel}",
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Android version: ${metadata.androidVersion}",
            modifier = Modifier.fillMaxWidth()
        )
    }
}