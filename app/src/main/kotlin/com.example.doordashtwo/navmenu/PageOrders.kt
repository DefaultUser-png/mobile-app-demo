package com.example.doordashtwo.navmenu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.Bullet
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.db_postgres.DbPostgres
import com.example.doordashtwo.navmenu.PageSearch.MatchItem
import com.example.doordashtwo.navmenu.PageSearch.MatchPlace
import com.example.doordashtwo.ui.icons.ic_shopping_bag
import com.example.doordashtwo.ui.icons.ic_shopping_bag_fill
import com.example.doordashtwo.ui.theme.AppTheme
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.sql.Date

/*
    04:53 // 15.12.2026
    One more
*/

class PageOrders: MenuPage(
    "Orders",
    ic_shopping_bag,
    ic_shopping_bag_fill,
    1
) {

    data class LogOrderItem(
        val name: String,
        val price: String,
        val discount: String,
        val amount: Int,
        val note: String
    )

    data class LogOrder(
        val orderId: Int,
        val deliverId: Int,
        val deliverName: String,
        val deliverSurname: String,
        val statusId: Byte,
        val dateInit: Date,
        val dateEnd: Date?,
        val items: List<LogOrderItem>
    )

    fun getOrders(list: SnapshotStateList<LogOrder>) {
        list.clear()
        val json: String
        if (DbPostgres.isValid()) {
            json = DbPostgres.fetchOrders(2)
        } else {
            val url: URL = javaClass.getResource("/example_orders.json") ?: URL("")
            json = url.readText()
        }
        val ordersArr = JSONArray(json)
        (0 until ordersArr.length()).forEach { x ->
            val orderStr: JSONObject = ordersArr.getJSONObject(x)

            val items: MutableList<LogOrderItem> = mutableListOf()
            val itemsArr = orderStr.getJSONArray("items")
            (0 until itemsArr.length()).forEach { y ->
                val itemStr: JSONObject = itemsArr.getJSONObject(y)
                items.add(
                    LogOrderItem(
                        name = itemStr.getString("name"),
                        price = itemStr.getString("price"),
                        discount = itemStr.optString("discount", ""),
                        amount = itemStr.getInt("amount"),
                        note = itemStr.getString("note")
                    )
                )
            }

            list.add(
                LogOrder(
                    orderId = 1,
                    deliverId = orderStr.getInt("deliverer_id"),
                    deliverName = orderStr.getString("deliverer_name"),
                    deliverSurname = orderStr.getString("deliverer_surname"),
                    statusId = orderStr.getInt("status_id").toByte(),
                    dateInit = Date(2026, 12, 15),
                    dateEnd = null,
                    items = items
                )
            )
        }
    }

    fun placeholderOrder(): LogOrder {
        val item = LogOrderItem(
            name = "Cheeseburger",
            price = "1.50",
            discount = "",
            amount = 2,
            note = "No cucumbers"
        )
        return LogOrder(
            orderId = 1,
            deliverId = 2,
            deliverName = "Name",
            deliverSurname = "Surname",
            statusId = 1,
            dateInit = Date(2026, 12, 15),
            dateEnd = null,
            items = listOf(item)
        )
    }

    @Composable
    override fun PageContent(modifier: Modifier) { OrdersScreen(modifier) }

    @Preview(showBackground = true)
    @Composable
    fun OrdersScreen(modifier: Modifier = Modifier) {
        val orders = remember { mutableStateListOf(placeholderOrder()) }

        AppTheme() {
            Surface(modifier = modifier) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Orders",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    ButtonGroup()
                    PullToRefreshBox(
                        isRefreshing = false,
                        onRefresh = { getOrders(orders) }
                    ) {
                        LazyColumn(modifier = Modifier.fillMaxSize(),) {
                           items(orders.size) { index -> CompOrder(orders[index]) }
                        }
                    }
                }
            }
        }
    }



    @Composable
    fun ButtonGroup() {
        val options = listOf("All", "Active", "Closed")
        var selectedIndex by remember { mutableIntStateOf(0) }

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

    @Preview(showBackground = true)
    @Composable
    fun CompOrder(order: LogOrder = placeholderOrder()) {
        Column() {
            Text(
                text = "#${order.orderId}",
                style = MaterialTheme.typography.headlineSmall
            )
            Row() {
                Column(modifier = Modifier.padding(end=40.dp)) {
                    Text(
                        text = "Hesburger",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Started: ${order.dateInit}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Status: Pending",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Column() {
                    order.items.indices.forEach { i -> CompItem(order.items[i], "Eur") }
                }
            }
            HorizontalDivider(
                modifier = Modifier.padding(top = 6.dp, bottom = 16.dp),
                thickness = 2.dp
            )
        }


    }

    @Composable
    fun CompItem(item: LogOrderItem, currency: String) {
        Column() {
            Row() {
                val itemName: String = if(item.amount > 1) "${item.name} x${item.amount}" else item.name
                Text(
                    modifier = Modifier.padding(end=8.dp),
                    text = "\u2022  $itemName - ${item.price} $currency",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            if(item.note.isNotEmpty()) {
                Text(
                    text = item.note,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}