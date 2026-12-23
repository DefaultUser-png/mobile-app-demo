package com.example.doordashtwo.data

data class OrderItem(
    val name: String = "Cheeseburger",
    val price: Int = 150,
    val amount: Int = 2,
    val note: String = "No cucumbers"
)