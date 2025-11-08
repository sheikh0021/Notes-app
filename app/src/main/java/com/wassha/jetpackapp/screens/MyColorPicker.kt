package com.wassha.jetpackapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import java.nio.file.WatchEvent


@Composable
fun MyColorPicker(selectedColor: Color, onColorSelected: (Color) -> Unit){
    //Color List

    val colorsList = listOf(
        Color("#f59597".toColorInt()),
        Color("#f38588".toColorInt()),
        Color("#FDB8E3".toColorInt()), // fixed (was #f8db8e3)
        Color("#FC09CC".toColorInt())
    )

    LazyRow(horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier.fillMaxWidth().padding(8.dp)) {

        items(colorsList) {
            Box(
                modifier = Modifier.size(40.dp).padding(4.dp).clip(CircleShape)
                    .background(color = it)
                    .border(
                        width = if (it == selectedColor) 4.dp else 0.dp,
                        color = if (it == selectedColor) Color.Black else Color.Transparent,
                        shape = CircleShape
                    )
                    .clickable{onColorSelected(it)}
            )
        }
    }
    }