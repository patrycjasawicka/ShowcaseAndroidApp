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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.showcaseapplication.SearchViewModel

@Composable
fun AppContent(viewModel: SearchViewModel) {
    val timeStamp by viewModel.getCurrentTimestampFlow().collectAsState("")
    val deviceModel by viewModel.getCurrentDeviceModelFlow().collectAsState("")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = timeStamp,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("timestamp_text")
        )
        Text(
            text = deviceModel,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("device_model_text")
        )
    }
}
