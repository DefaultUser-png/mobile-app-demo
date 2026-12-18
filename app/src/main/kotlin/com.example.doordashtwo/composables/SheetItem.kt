package com.example.doordashtwo.composables

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.ui.icons.ic_search
import kotlinx.coroutines.launch
import java.lang.Math.ceilDiv

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun Screen() {
    val showSheet = remember { mutableStateOf(false) }
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                text = { Text("Show bottom sheet") },
                icon =  { Icon(ic_search, null) },
                onClick = {
                    showSheet.value = true
                }
            )
        }
    ) { contentPadding ->
        ItemSheet(Item(), "Eur", showSheet)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemSheet(item: Item, currency: String, show: MutableState<Boolean>) {
    val sheetState = rememberBottomSheetState(SheetValue.Hidden)
    val scope = rememberCoroutineScope()

    if (show.value) {
        ModalBottomSheet(
            onDismissRequest = { show.value = false },
            sheetState = sheetState
        ) {
            Box() {
                Button(onClick = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (!sheetState.isVisible) show.value = false
                    }
                }) {
                    Text("Hide bottom sheet")
                }
                ItemSheetSurface(item, currency)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
internal fun ItemSheetSurface(item: Item = Item(), currency: String = "Eur") {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            if (item.imageLink.isNotEmpty()) {
                AsyncImage(
                    modifier = Modifier
                        .height(166.dp),
                    //.clip(RoundedCornerShape(8.dp)),
                    model = item.imageLink,
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth
                )
            }
        }
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceDim, RoundedCornerShape(8.dp))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    if (item.tagId > 0)
                        TagItem(
                            FoodLabel.entries[item.tagId.toInt()].text,
                            FoodLabel.entries[item.tagId.toInt()].color,
                            Color.DarkGray
                        )
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    val multiBy: Int = 100 - item.discount
                    Text(
                        modifier = Modifier.padding(end = 4.dp),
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

                    Text(
                        text = item.desc,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = item.disclaimer,
                        style = MaterialTheme.typography.bodyLarge
                    )

                }
            }

        }
        items(item.bonuses.size) { i -> CheckColumn(item.bonuses[i], currency) }

    }
}
