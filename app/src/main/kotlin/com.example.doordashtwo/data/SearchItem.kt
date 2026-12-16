package com.example.doordashtwo.data

data class SearchItem (
    val id: Int,
    val name: String,
    val price: Int,
    val discount: Byte,
    val tagId: Byte,
    val imageLink: String
)