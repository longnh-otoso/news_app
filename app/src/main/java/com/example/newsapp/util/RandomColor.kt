package com.example.newsapp.util

import androidx.compose.ui.graphics.Color
import kotlin.random.Random

object RandomColor {
    fun getRandomColor(): Color {
        return Color(
            red = Random.nextInt(256),
            green = Random.nextInt(256),
            blue = Random.nextInt(256)
        )
    }
}
