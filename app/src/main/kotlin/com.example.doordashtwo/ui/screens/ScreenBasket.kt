package com.example.doordashtwo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.BasketItem
import com.example.doordashtwo.data.Order
import com.example.doordashtwo.data.OrderItem
import com.example.doordashtwo.dbAvailable
import com.example.doordashtwo.ui.icons.ic_shopping_bag
import com.example.doordashtwo.ui.icons.ic_shopping_bag_fill
import com.example.doordashtwo.viewmodels.BasketViewModel
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import com.example.test.ic_arrow_back
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.sql.Date
import java.util.Currency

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
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom=16.dp),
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
                    onClick = { vm.clear() },
                    content = {
                        Text(
                            text = "Clear all",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                )

            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(vm.items.size) {
                    index -> CompItem(vm.items[index], vm.currency.value)
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            modifier = Modifier.padding(end=8.dp),
                            onClick = { vm.proceed() },
                            content = {
                                Text(
                                    text = "Proceed",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        )
                        Text(
                            text = "Total cost: ${vm.sum.value} ${vm.currency.value}",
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
    onRemove: (Int) -> Unit = {}
) {
    Column() {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            val itemName: String = if(item.amount > 1) "${item.name} x${item.amount}" else item.name
            Text(
                modifier = Modifier.padding(end=8.dp),
                text = "\u2022  $itemName",
                style = MaterialTheme.typography.bodyLarge
            )
            Row (
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    modifier = Modifier.padding(end=8.dp),
                    text = "${formatDec(item.price)} $currency",
                    style = MaterialTheme.typography.bodyLarge
                )
                TextButton(
                    onClick = { onRemove(1) },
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
                modifier = Modifier.padding(bottom=8.dp),
                text = item.note,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 6.dp),
        thickness = 2.dp
    )

}
