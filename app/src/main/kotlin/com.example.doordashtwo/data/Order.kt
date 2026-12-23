package com.example.doordashtwo.data

import java.sql.Date
import java.sql.Timestamp

data class Order(
    val orderId: Int = 1,
    val deliverId: Int = 2,
    val deliverName: String = "Name",
    val deliverSurname: String = "Surname",
    val currency: String = "Eur",
    val statusId: Byte = 1,
    val timestampInit: Timestamp = Timestamp(0, 0, 0, 0, 0, 0, 0),
    val timestampEnd: Timestamp? = null,
    val items: List<OrderItem> = listOf(OrderItem(), OrderItem())
)
