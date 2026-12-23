package com.example.doordashtwo.viewmodels.navPages

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.common.runOrLoad
import com.example.doordashtwo.data.Order
import com.example.doordashtwo.data.OrderItem
import com.example.doordashtwo.ui.icons.ic_shopping_bag
import com.example.doordashtwo.ui.icons.ic_shopping_bag_fill
import kotlinx.datetime.LocalDateTime
import org.json.JSONArray
import org.json.JSONObject
import java.sql.Date
import java.sql.Timestamp
import java.text.SimpleDateFormat
import java.time.format.DateTimeFormatter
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
    val sdf: SimpleDateFormat = SimpleDateFormat()
    val orders: SnapshotStateList<Order> = mutableStateListOf()

    fun getOrders() {
        executor.execute {
            val json: String = runOrLoad(
                { DbDriver.getOrders(1) },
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
                                price = itemStr.getInt("price"),
                                amount = itemStr.getInt("amount"),
                                note = itemStr.getString("note")
                            )
                        )
                    }

                    val time: String = orderStr.getString("date_init").replaceFirst('T', ' ')
                    orders.add(
                        Order(
                            orderId = orderStr.getInt("order_id"),
                            deliverId = orderStr.getInt("deliverer_id"),
                            deliverName = orderStr.getString("deliverer_name"),
                            deliverSurname = orderStr.getString("deliverer_surname"),
                            currency = orderStr.getString("currency"),
                            statusId = orderStr.getInt("status_id").toByte(),
                            timestampInit = Timestamp.valueOf(time),
                            timestampEnd = null,
                            items = items
                        )
                    )
                }
            }
        }
    }
}
