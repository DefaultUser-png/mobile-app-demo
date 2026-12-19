package com.example.doordashtwo.data

class OptionsBonus(
    desc: String = "Choose a drink",
    discount: Byte = 0,
    required: Boolean = true,
    multiple: Boolean = false,
    itmsName: List<String> = listOf("Drink", "Drink", "Drink", "Drink"),
    itmsPrice: List<Int> = listOf(220, 220, 220, 220),
    val itmsId: List<Int> = listOf(1, 1, 1, 1)
): Options (
    desc,
    discount,
    required,
    multiple,
    itmsName,
    itmsPrice
)