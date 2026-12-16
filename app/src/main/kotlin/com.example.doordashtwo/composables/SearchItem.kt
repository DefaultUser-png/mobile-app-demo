package com.example.doordashtwo.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.SearchItem
import java.lang.Math.ceilDiv

@Composable
fun SearchItem(item: SearchItem, currency: String) {
    Column(
        modifier = Modifier
            .padding(bottom=24.dp, end=12.dp)
            .width(136.dp)
    ) {
        if (item.imageLink.isNotEmpty()) {
            Box() {
                AsyncImage(
                    modifier = Modifier
                        .size(136.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    model = item.imageLink,
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                Column(
                    modifier = Modifier.padding(start=4.dp, top=4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if(item.tagId > 0)
                        ItemTag(
                            FoodLabel.entries[item.tagId.toInt()].text,
                            FoodLabel.entries[item.tagId.toInt()].color,
                            Color.DarkGray
                        )
                    if(item.discount != 0.toByte()) {
                        ItemTag("-" + item.discount.toString() + "%", Color.Red)
                    }
                }
            }
        }
        Text(
            modifier = Modifier.padding(top=4.dp),
            text = item.name,
            style = MaterialTheme.typography.labelLarge,
            softWrap = true,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        if(item.discount != 0.toByte()) {
            Row() {
                val multiBy: Int = 100-item.discount
                Text(
                    modifier = Modifier.padding(end=4.dp),
                    text = formatDec(ceilDiv(item.price * multiBy, 100)) + " " + currency,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.error
                )
                Text(
                    text = formatDec(item.price) + currency,
                    style = MaterialTheme.typography.labelMedium.copy(
                        textDecoration = TextDecoration.LineThrough
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }
        } else {
            Text(
                text = formatDec(item.price) + currency,
                style = MaterialTheme.typography.labelMedium
            )
        }

    }
}