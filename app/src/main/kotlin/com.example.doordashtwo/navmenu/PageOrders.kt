package com.example.doordashtwo.navmenu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.ui.icons.ic_shopping_bag
import com.example.doordashtwo.ui.icons.ic_shopping_bag_fill
import java.sql.Date

class PageOrders(
    override val label: String = "Orders",
    override val icon: ImageVector = ic_shopping_bag,
    override val iconSelected: ImageVector = ic_shopping_bag_fill,
    override val notifs: Byte = 0
) : MenuPage {

    data class MatchOrderItem(
        val name: String,
        val cost: Int,
        val amount: Int
    )


    data class Deliverer(
        val name: String
    )

    data class MatchOrder(
        val id: Int,
        val date: Date,
        val complete: Boolean,
        val items: Array<MatchOrderItem>
    )


    fun placeholderBlockOrder(): MatchOrder {
        return MatchOrder(
            id = 95309,
            date = Date(9999),
            complete = false,
            items = arrayOf(
                MatchOrderItem(
                    name = "Burger",
                    cost = 599,
                    amount = 2
                ),
                MatchOrderItem(
                    name = "Fries",
                    cost = 199,
                    amount = 2
                )
            )
        )
    }

    @Composable
    override fun PageContent(modifier: Modifier) {
        Column(modifier = modifier) {
            Text(text = "My Profile");
            ButtonGroup()
            LazyColumn() {
                items(10) { index ->
                    BlockOrder()
                }
            }
        }
    }

    @Composable
    fun ButtonGroup() {
        val options = listOf("All", "Active", "Closed")
        var selectedIndex by remember { mutableIntStateOf(0) }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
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
    fun BlockOrder(order: MatchOrder = placeholderBlockOrder()) {
        Column() {
            Text("#95309")
            Text("15 Nov")
            Button(
                onClick = {}
            ) { Text("Follow") }
            Text("Pending")
            Text("Hesburger")
            BlockOrderItem("x2 Burgers", 1299, "Eur")
            BlockOrderItem("x2 Fries", 299, "Eur")
        }
    }


    @Composable
    fun BlockOrderItem(name: String, cost: Int, currency: String) {
        Row() {
            Text(name);
            Text(cost.toString() + currency);
        }
    }
}