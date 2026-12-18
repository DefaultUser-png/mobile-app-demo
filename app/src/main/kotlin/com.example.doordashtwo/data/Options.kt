package com.example.doordashtwo.data

open class Options (
    val desc: String = "Add extra",
    val discount: Byte = 0,
    val required: Boolean = false,
    val multiple: Boolean = false,
    val itmsName: List<String> = listOf("Peperoni", "Salami", "Ham", "Bacon", "Onion", "Tomato"),
    val itmsPrice: List<Int> = listOf(300, 300, 300, 300, 150, 150)
)