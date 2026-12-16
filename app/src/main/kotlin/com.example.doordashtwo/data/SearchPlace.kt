package com.example.doordashtwo.data

data class SearchPlace (
    val id: Int,
    val name: String,
    val address: String,
    val imageLink: String,
    val currency: String,
    val estCost: Int,
    val estTimeMin: Int,
    val estTimeMax: Int,
    val estStars: Int,
    val estRates: Int,
    val items: List<SearchItem>
)