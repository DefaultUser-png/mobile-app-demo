package com.example.doordashtwo.ui.components

import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import com.example.doordashtwo.data.SearchItem
import com.example.doordashtwo.data.SearchPlace
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.net.URL
import java.util.concurrent.Executors
import kotlin.Int

@Preview(showBackground = true)
@Composable
fun SearchItem(item: SearchItem = SearchItem(), currency: String = "Eur", onClick: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .padding(bottom=24.dp, end=12.dp)
            .width(136.dp)
            .clickable(
                enabled = true,
                onClick = onClick
            )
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
                ) { ColumnTagItem(item) }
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