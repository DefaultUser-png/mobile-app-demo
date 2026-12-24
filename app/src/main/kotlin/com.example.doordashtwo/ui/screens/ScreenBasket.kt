package com.example.doordashtwo.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doordashtwo.common.applyDiscount
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.BasketItem
import com.example.doordashtwo.viewmodels.BasketViewModel
import com.example.test.ic_arrow_back

@Preview(showBackground = true)
@Composable
fun ScreenBasket(
    vm: BasketViewModel = viewModel {
        BasketViewModel(
            items = mutableStateListOf(BasketItem(), BasketItem(), BasketItem())
        )
    }
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .fillMaxSize()
                .padding(vertical = 12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start=8.dp, end=8.dp, bottom=16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = vm.onBackClick
                    ) {
                        Icon(
                            imageVector = ic_arrow_back,
                            contentDescription = null
                        )
                    }
                    Text(
                        modifier = Modifier.padding(start = 6.dp),
                        text = "Basket",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }

                TextButton(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    onClick = {
                        vm.clear()
                        vm.onBackClick()
                    },
                    content = {
                        Text(
                            text = "Clear all",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                )

            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
            ) {
                items(vm.items.size) {
                    i -> CompItem(
                        item = vm.items[i],
                        currency = vm.currency.value,
                        onRemoveClick = { vm.removeItem(i) }
                    )
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            modifier = Modifier.padding(end=12.dp),
                            enabled = ( vm.items.isNotEmpty() ),
                            onClick = { vm.proceed() },
                            colors = ButtonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                                disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            content = {
                                Text(
                                    text = "Proceed",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        )
                        val price: String = formatDec(vm.sum.value)
                        Text(
                            text = "Total cost: $price ${vm.currency.value}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun CompItem(
    item: BasketItem = BasketItem(),
    currency: String = "Eur",
    onRemoveClick: () -> Unit = {}
) {
    Column() {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            val itemName: String = if(item.amount > 1) "${item.name} x${item.amount}" else item.name
            Text(
                modifier = Modifier
                    .padding(end=8.dp)
                    .width(220.dp),
                text = "\u2022  $itemName",
                style = MaterialTheme.typography.bodyLarge,
                softWrap = true
            )
            Row (
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically
            ){
                if(item.discount > 0) {
                    Column {
                        Text(
                            modifier = Modifier.padding(end=8.dp),
                            text = "${formatDec(item.price)} $currency",
                            style = MaterialTheme.typography.bodySmall.copy(
                                textDecoration = TextDecoration.LineThrough
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        val newPrice: String = formatDec(
                            applyDiscount(item.price, item.discount)
                        )
                        Text(
                            modifier = Modifier.padding(end=8.dp),
                            text = "$newPrice $currency",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                } else {
                    Text(
                        modifier = Modifier.padding(end=8.dp),
                        text = "${formatDec(item.price)} $currency",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                TextButton(
                    onClick = onRemoveClick,
                    content = {
                        Text(
                            text = "x",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                )
            }
        }
        if(item.note.isNotEmpty()) {
            Text(
                modifier = Modifier
                    .padding(bottom=8.dp)
                    .width(220.dp),
                text = item.note,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                softWrap = true
            )
        }
    }
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 6.dp),
        thickness = 2.dp
    )

}
