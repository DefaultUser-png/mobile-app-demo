package com.example.doordashtwo

import com.example.doordashtwo.common.DbDriver
import org.json.JSONArray
import org.junit.Test

class DbDataTest {
    fun getFirstItemName(keyword: String) {
        println("Keyword: $keyword")
        val result: String = DbDriver.fetchSearch(keyword)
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
        assert(DbDriver.fetchSearch("Burger").isNotEmpty())
        getFirstItemName("Piza")
        getFirstItemName("Cheze")
        getFirstItemName("Gavric")

        println(DbDriver.fetchItem(2) + "\n")
        println(DbDriver.fetchItem(5) + "\n")

        println(DbDriver.fetchPlace(1) + "\n")

        println(DbDriver.fetchOrders(2) + "\n")
    }
}