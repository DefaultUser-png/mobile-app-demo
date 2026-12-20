package com.example.doordashtwo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp

@Composable
fun TagItem(
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.labelMedium,
    text: String,
    colorBg: Color,
    colorText: Color = Color.White
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.background(colorBg, RoundedCornerShape(4.dp))
    ) {
        Text(
            text = text,
            color = colorText,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
            style = style
        )
    }
}