package com.example.doordashtwo.ui.screens.navMenu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.Order
import com.example.doordashtwo.data.OrderItem
import com.example.doordashtwo.dbAvailable
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import java.text.SimpleDateFormat

@Preview(showBackground = true)
@Composable
fun PageOrders(modifier: Modifier = Modifier, vm: OrdersViewModel = viewModel()) {
    LaunchedEffect(dbAvailable.value) {
        vm.getOrders()
    }
    Surface(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            ButtonGroup()
            PullToRefreshBox(
                isRefreshing = false,
                onRefresh = { vm.getOrders() }
            ) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(vm.orders.size) { index -> CompOrder(vm.orders[index], vm.sdf) }
                }
            }
        }
    }
}


@Composable
private fun ButtonGroup() {
    val options = listOf("All", "Active", "Closed")
    var selectedIndex by remember { mutableIntStateOf(0) }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            options.forEachIndexed { index, label ->
                ToggleButton(
                    checked = selectedIndex == index,
                    onCheckedChange = { selectedIndex = index },
                    shapes =
                        when (index) {
                            0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                            options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                            else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                        },
                    modifier = Modifier.semantics { role = Role.RadioButton },
                ) {
                    Text(label)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CompOrder(order: Order = Order(), sdf: SimpleDateFormat = SimpleDateFormat()) {
    Column() {
        Box(
            modifier = Modifier
                .padding(bottom = 12.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier.padding(end=10.dp),
                    text = "#${order.orderId}",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "${sdf.format(order.timestampInit)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row (
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier.padding(end=4.dp),
                    text = "Pending",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    modifier = Modifier.size(22.dp),
                    imageVector = ic_schedule,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        var total: Int = 0
        order.items.indices.forEach {
            i ->
            CompItem(order.items[i], order.currency, order.items.size == 1)
            total += order.items[i].price
        }
        if(order.items.size > 1)
            Box(
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                val price: String = formatDec(total)
                Text(
                    modifier = Modifier.padding(end=8.dp),
                    text = "Total: $price ${order.currency}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp, bottom = 18.dp),
            thickness = 2.dp
        )
    }


}

// Todo
@Composable
private fun CompItem(item: OrderItem, currency: String, onlyItem: Boolean) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            val itemName: String = if(item.amount > 1) "${item.name} x${item.amount}" else item.name
            Text(
                modifier = Modifier
                    .padding(end=8.dp)
                    .width(280.dp),
                text = "\u2022  $itemName",
                style = MaterialTheme.typography.bodyLarge,
                softWrap = true
            )
            Row (
                modifier = Modifier.align(Alignment.CenterEnd),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val price: String = formatDec(item.price)
                Text(
                    modifier = Modifier.padding(end=8.dp),
                    text = "$price $currency",
                    style = MaterialTheme.typography.bodyLarge,
                    color =
                        if(onlyItem) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                )
            }
        }
        if(item.note.isNotEmpty() && item.note != "null") {
            Text(
                modifier = Modifier.width(280.dp),
                text = item.note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                softWrap = true
            )
        }
    }
}