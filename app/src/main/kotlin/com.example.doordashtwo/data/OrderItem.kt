package com.example.doordashtwo.data

data class OrderItem(
    val name: String = "Cheeseburger",
    val price: String = "1.50",
    val discount: String = "",
    val amount: Int = 2,
    val note: String = "No cucumbers"
)