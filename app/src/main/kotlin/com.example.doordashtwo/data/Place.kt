package com.example.doordashtwo.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.snapshots.SnapshotStateMap

data class Place (
    val id: Int = 1,
    val name: String = "Place",
    val legalName: String = "LegalName",
    val businessRegName: String = "Business Registration Name",
    val address: String = "Address",
    val billingAddress: String = "Billing Address",
    val email: String = "Email@email.com",
    val website: String = "https://website.com",
    val phone: String = "222222222",
    val regCode: String = "293293933",
    val timeOpen: Int = 1100,
    val timeClosed: Int = 2245,
    val imageLogoLink: String = "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images",
    val imageBannerLink: String = "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images",
    val currency: String = "Eur",
    val services: List<Int> = listOf(1, 2),
    val itemsMapped: Map<Int, SearchItem> = mapOf(),//mapOf(1 to SearchItem(), 2 to SearchItem()),
    val categories: List<Category> = listOf(Category(), Category()),
    val estCost: Int = 139,
    val estTimeMin: Int = 15,
    val estTimeMax: Int = 35,
    val estStars: Int = 47,
    val estRates: Int = 5000,
)