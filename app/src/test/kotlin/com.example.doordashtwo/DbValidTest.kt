package com.example.doordashtwo

import com.example.doordashtwo.common.DbDriver
import org.junit.Test

class DbValidTest {
    @Test
    fun test() {
        DbDriver.connect()
        assert(DbDriver.isValid())
        assert(DbDriver.fetchSearch("Burger").isNotEmpty())
        assert(DbDriver.fetchItem(1).isNotEmpty())
        assert(DbDriver.fetchPlace(1).isNotEmpty())
        //assert(DbDriver.fetchOrders(1).isNotEmpty())
        assert(DbDriver.fetchItemTypes().isNotEmpty())
    }
}