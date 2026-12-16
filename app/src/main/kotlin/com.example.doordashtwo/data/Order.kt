package com.example.doordashtwo.data

import java.sql.Date

data class Order(
    val orderId: Int,
    val deliverId: Int,
    val deliverName: String,
    val deliverSurname: String,
    val statusId: Byte,
    val dateInit: Date,
    val dateEnd: Date?,
    val items: List<OrderItem>
)