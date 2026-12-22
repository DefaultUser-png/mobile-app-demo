package com.example.doordashtwo.ui.screens

import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue.Expanded
import androidx.compose.material3.SheetValue.Hidden
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import com.example.doordashtwo.ui.components.CheckColumn
import com.example.doordashtwo.ui.components.TagItem
import com.example.doordashtwo.ui.icons.ic_close
import com.example.doordashtwo.viewmodels.SheetItemViewModel
import com.example.test.ic_arrow_back
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.net.URL
import java.util.concurrent.Executors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemSheet(vm: SheetItemViewModel = viewModel()) {
    val scope: CoroutineScope = rememberCoroutineScope()
    if (vm.isVisible.value) {
        ModalBottomSheet(
            onDismissRequest = { vm.hideSheet(scope) },
            sheetState = vm.sheetState,
            properties = ModalBottomSheetProperties()
        ) {
            if(vm.itemState.value != null)
                ItemSheetSurface(vm)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ItemSheetSurface(
    vm: SheetItemViewModel = viewModel {
        SheetItemViewModel(
            isVisible = mutableStateOf(true),
            itemState = mutableStateOf(Item())
        )
    }
) {
    val item: Item = vm.itemState.value!!
    val scope: CoroutineScope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                if (item.imageLink.isNotEmpty()) {
                    AsyncImage(
                        modifier = Modifier.height(256.dp),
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
                                text = FoodLabel.entries[item.tagId.toInt()].text,
                                colorBg = FoodLabel.entries[item.tagId.toInt()].color,
                                colorText = Color.DarkGray,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        Text(
                            modifier = Modifier.padding(top=4.dp),
                            text = item.name,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        if (item.discount > 0) {
                            val multiBy: Int = 100 - item.discount
                            Text(
                                modifier = Modifier.padding(end = 4.dp),
                                text = formatDec(ceilDiv(item.price * multiBy, 100)) + " " + item.currency,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.error
                            )
                            Text(
                                text = formatDec(item.price) + item.currency,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    textDecoration = TextDecoration.LineThrough
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            Text(
                                modifier = Modifier.padding(end = 4.dp),
                                text = formatDec(item.price) + " " + item.currency,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 6.dp, bottom = 16.dp),
                            thickness = 2.dp
                        )
                        if(item.desc.isNotEmpty() && item.desc != "null")
                            Text(
                                text = item.desc,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        if(item.disclaimer.isNotEmpty() && item.disclaimer != "null")
                            Text(
                                text = item.disclaimer,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyLarge
                            )

                    }
                }

            }
            items(item.bonuses.size) {
                    i -> CheckColumn(
                opts = item.bonuses[i],
                currency = item.currency,
                selected = vm.bonusesSelected[i],
                onItemClick = { vm.calcItemPrice() }
            )
            }
            items(item.traits.size) {
                    i -> CheckColumn(
                opts = item.traits[i],
                currency = item.currency,
                selected = vm.traitsSelected[i],
                onItemClick = { vm.calcItemPrice() }
            )
            }
            item {
                Row (
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row (verticalAlignment = Alignment.CenterVertically) {
                        TextButton(
                            enabled = (vm.amountState.value > 1),
                            onClick = {
                                vm.amountState.value--
                                vm.calcItemPrice()
                            }
                        ) {
                            Text(
                                text = "-",
                                style = MaterialTheme.typography.headlineMedium,
                                //color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Text(
                            modifier = Modifier.padding(horizontal=6.dp, vertical = 6.dp),
                            text = vm.amountState.value.toString(),
                            style = MaterialTheme.typography.headlineMedium,
                            //color = MaterialTheme.colorScheme.onPrimary
                        )
                        TextButton(
                            onClick = {
                                vm.amountState.value++
                                vm.calcItemPrice()
                            }
                        ) {
                            Text(
                                text = "+",
                                style = MaterialTheme.typography.headlineMedium,
                                //color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                    TextButton(
                        modifier = Modifier.padding(end=8.dp),
                        onClick = { },
                        content = {
                            val price: String = formatDec(vm.totalPriceState.value)
                            Text(
                                text = "Add ($price ${item.currency})",
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }
                    )
                }
            }
        }


        CancelButton({ vm.hideSheet(scope) })
    }
}

@Composable
private fun CancelButton(
    onClick: () -> Unit = {},
    onAdd: () -> Unit = {}
) {
    OutlinedIconButton(
        onClick = onClick
    ) {
        Icon(
            imageVector = ic_close,
            contentDescription = null
        )
    }
}

