package com.example.doordashtwo.data

import androidx.compose.ui.graphics.Color

enum class FoodLabel(val text: String, val color: Color) {
    NONE("", Color.Transparent),
    POPULAR("Popular", Color.Yellow),
    NEW("New", Color.Yellow),
    LIMITED("Limited", Color.Yellow)
}