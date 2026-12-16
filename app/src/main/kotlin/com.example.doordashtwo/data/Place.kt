package com.example.doordashtwo.data

import java.math.BigInteger

data class Place (
    val id: Int,
    val name: String,
    val legalName: String,
    val businessRegName: String,
    val address: String,
    val billingAddress: String,
    val email: String,
    val website: String,
    val phone: String,
    val regCode: BigInteger,
    val timeOpen: Int,
    val timeClosed: Int,
    val imageLink: String,
    val currency: String,
    val services: List<Int>,
    val items: List<SearchItem>,
    val categories: List<SearchItem>,
    val estCost: Int,
    val estTimeMin: Int,
    val estTimeMax: Int,
    val estStars: Int,
    val estRates: Int,
)