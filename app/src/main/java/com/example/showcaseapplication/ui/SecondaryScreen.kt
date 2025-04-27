package com.example.showcaseapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.showcaseapplication.SecondaryViewModel

@Composable
fun SecondaryScreen(secondaryViewModel: SecondaryViewModel) {
    val counterValue by secondaryViewModel.getCounterValue().collectAsState(0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to second screen!", color = Color.Black)
        Text(text = "Counter Value: $counterValue", color = Color.Black)
        Button(onClick = { secondaryViewModel.increaseCounter() }) {
            Text(text = "+")
        }
    }
}