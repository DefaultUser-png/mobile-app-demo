package com.example.doordashtwo

import com.example.doordashtwo.db_postgres.DbPostgres
import org.json.JSONArray
import org.junit.Test
import java.lang.Thread.sleep

class DbUnitTest {
    fun getFirstItemName(keyword: String) {
        println("Keyword: $keyword")
        val result: String = DbPostgres.fetchSearch(keyword)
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
    fun test_connection() {
        // This test does actually connect to the database, unlike the app
        DbPostgres.connect()
        assert(DbPostgres.isValid())
        assert(DbPostgres.fetchSearch("Burger").isNotEmpty())
        getFirstItemName("Piza")
        getFirstItemName("Cheze")
        getFirstItemName("Gavric")

        println(DbPostgres.fetchItem(2) + "\n")
        println(DbPostgres.fetchItem(5) + "\n")

        println(DbPostgres.fetchPlace(1) + "\n")

        println(DbPostgres.fetchOrders(2) + "\n")
    }
}