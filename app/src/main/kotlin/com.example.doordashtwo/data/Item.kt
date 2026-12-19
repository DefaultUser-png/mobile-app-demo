package com.example.doordashtwo.data

data class Item (
    val name: String = "Placeholder",
    val desc: String = "Words words",
    val disclaimer: String = "Contains something something allergic",
    val currency: String = "Eur",
    val price: Int = 2075,
    val discount: Byte = 30,
    val tagId: Byte = FoodLabel.NEW.ordinal.toByte(),
    val imageLink: String = "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images",
    val bonuses: List<OptionsBonus> = listOf(OptionsBonus(), OptionsBonus(), OptionsBonus()),
    val traits: List<Options> = listOf(Options())
)