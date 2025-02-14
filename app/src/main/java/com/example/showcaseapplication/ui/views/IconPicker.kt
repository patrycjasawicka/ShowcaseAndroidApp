package com.example.showcaseapplication.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.showcaseapplication.ui.Constants


@Composable
fun IconPicker(onIconSelected: (Int) -> Unit) {
    Row {
        Constants.noteIcons.forEach { icon ->
            Image(
                painter = painterResource(icon),
                contentDescription = "Select Icon",
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onIconSelected(icon) }
                    .padding(4.dp)
            )
        }
    }
}