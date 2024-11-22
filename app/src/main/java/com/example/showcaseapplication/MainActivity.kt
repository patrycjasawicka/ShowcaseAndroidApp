package com.example.showcaseapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.showcaseapplication.ui.theme.ShowcaseApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShowcaseApplicationTheme {
                Example1Screen()
            }
        }
    }
}

@Composable
fun Example1Screen() {
    Image(
        painterResource(R.drawable.ic_launcher_background),
        contentDescription = null,
        Modifier
            .fillMaxSize()
            .size(50.dp)

    )
}

@Composable
fun Example2Screen() {
    Image(
        painterResource(R.drawable.ic_launcher_background),
        contentDescription = null,
        Modifier
            .fillMaxSize()
            .wrapContentSize()
            .size(50.dp)
    )
}

@Composable
fun Example3Screen() {
    Image(
        painterResource(R.drawable.ic_launcher_background),
        contentDescription = null,
        Modifier
            .clip(CircleShape)
            .padding(10.dp)
            .size(100.dp)
    )
}