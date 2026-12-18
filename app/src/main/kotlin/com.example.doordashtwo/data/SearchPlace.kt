package com.example.doordashtwo.data

data class SearchPlace (
    val id: Int = 1,
    val name: String = "Restaurant",
    val address: String = "Address",
    val imageLink: String = "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images",
    val currency: String = "Eur",
    val estCost: Int = 399,
    val estTimeMin: Int = 30,
    val estTimeMax: Int = 50,
    val estStars: Int = 48,
    val estRates: Int = 8605,
    val items: List<SearchItem> = listOf(SearchItem(), SearchItem(), SearchItem(), SearchItem(), SearchItem(), SearchItem(), SearchItem())
)