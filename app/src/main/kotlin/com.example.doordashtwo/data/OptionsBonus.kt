package com.example.doordashtwo.data

data class OptionsBonus(
    val itmsId: List<Int> = listOf(1, 1, 1, 1)
): Options (
    desc = "Choose a drink",
    discount = 0,
    required = true,
    multiple = false,
    itmsName = listOf("Drink", "Drink", "Drink", "Drink"),
    itmsPrice = listOf(220, 220, 220, 220)
)