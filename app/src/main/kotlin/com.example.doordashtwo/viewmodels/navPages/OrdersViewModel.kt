package com.example.doordashtwo.viewmodels.navPages

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.runOrLoad
import com.example.doordashtwo.data.Order
import com.example.doordashtwo.data.OrderItem
import com.example.doordashtwo.data.SearchPlace
import com.example.doordashtwo.ui.icons.ic_shopping_bag
import com.example.doordashtwo.ui.icons.ic_shopping_bag_fill
import com.example.doordashtwo.ui.screens.navMenu.PageOrders
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.sql.Date
import java.util.concurrent.Executors

/*
    04:53 // 15.12.2026
    One more
*/

class OrdersViewModel(
    label: String = "Orders",
    icon: ImageVector = ic_shopping_bag,
    iconSelected: ImageVector = ic_shopping_bag_fill,
    notifs: Byte = 0
): NavPageViewModel (
    label,
    icon,
    iconSelected,
    notifs
) {
    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())
    val orders: SnapshotStateList<Order> = mutableStateListOf()

    fun getOrders() {
        executor.execute {
            val json: String = runOrLoad(
                { DbDriver.fetchOrders(2) },
                "example_orders"
            ) ?: return@execute

            handler.post {
                orders.clear()
                val ordersArr = JSONArray(json)
                for (x in 0..<ordersArr.length()) {
                    val orderStr: JSONObject = ordersArr.getJSONObject(x)

                    val items: MutableList<OrderItem> = mutableListOf()
                    val itemsArr = orderStr.getJSONArray("items")
                    for (y in 0..<itemsArr.length()) {
                        val itemStr: JSONObject = itemsArr.getJSONObject(y)
                        items.add(
                            OrderItem(
                                name = itemStr.getString("name"),
                                price = itemStr.getString("price"),
                                discount = itemStr.optString("discount", ""),
                                amount = itemStr.getInt("amount"),
                                note = itemStr.getString("note")
                            )
                        )
                    }

                    orders.add(
                        Order(
                            orderId = 1,
                            deliverId = orderStr.getInt("deliverer_id"),
                            deliverName = orderStr.getString("deliverer_name"),
                            deliverSurname = orderStr.getString("deliverer_surname"),
                            currency = orderStr.getString("currency"),
                            statusId = orderStr.getInt("status_id").toByte(),
                            dateInit = Date(2026, 12, 15),
                            dateEnd = null,
                            items = items
                        )
                    )
                }
            }
        }
    }
}
