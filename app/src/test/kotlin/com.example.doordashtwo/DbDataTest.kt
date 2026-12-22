package com.example.doordashtwo

import com.example.doordashtwo.common.DbDriver
import org.json.JSONArray
import org.junit.Test

class DbDataTest {
    fun getFirstItemName(keyword: String) {
        println("Keyword: $keyword")
        val result: String = DbDriver.getSearch(keyword)
        println("Result: $result")
        val json = JSONArray(result)
        val itemName: String = json
                .getJSONObject(0)
                .getJSONArray("items")
                .getJSONObject(0)
                .getString("name")
        println("1st suggestion: $itemName\n")
    }

    @Test
    fun test() {
        DbDriver.connect()
        assert(DbDriver.isValid())
        assert(DbDriver.getSearch("Burger").isNotEmpty())
        getFirstItemName("Piza")
        getFirstItemName("Cheze")
        getFirstItemName("Gavric")

        println(DbDriver.getItem(2) + "\n")
        println(DbDriver.getItem(5) + "\n")

        println(DbDriver.getPlace(1) + "\n")

        println(DbDriver.getOrders(2) + "\n")
    }
}