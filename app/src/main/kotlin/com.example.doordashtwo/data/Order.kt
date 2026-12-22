package com.example.doordashtwo.data

import java.sql.Date

data class Order(
    val orderId: Int = 1,
    val deliverId: Int = 2,
    val deliverName: String = "Name",
    val deliverSurname: String = "Surname",
    val currency: String = "Eur", // Todo
    val statusId: Byte = 1,
    val dateInit: Date = Date(2026, 12, 15),
    val dateEnd: Date? = null,
    val items: List<OrderItem> = listOf(OrderItem(), OrderItem())
)
