package com.example.doordashtwo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.SearchItem

@Preview(showBackground = true)
@Composable
fun ColumnTagItem(item: SearchItem = SearchItem()) {
    Column(
        modifier = Modifier.padding(start = 4.dp, top = 4.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        if (item.tagId > 1) {
            val id: Int = item.tagId.toInt() - 2
            TagItem(
                text = FoodLabel.entries[id].text,
                colorBg = FoodLabel.entries[id].color,
                colorText = Color.DarkGray
            )
        }
        if (item.discount != 0.toByte()) {
            TagItem(
                text = "-" + item.discount.toString() + "%",
                colorBg = Color.Red
            )
        }
    }
}