package com.example.doordashtwo

import com.example.doordashtwo.common.DbDriver
import org.junit.Test

class DbValidTest {
    @Test
    fun test() {
        DbDriver.connect()
        assert(DbDriver.isValid())
        assert(DbDriver.getSearch("Burger").isNotEmpty())
        assert(DbDriver.getItem(1).isNotEmpty())
        assert(DbDriver.getPlace(1).isNotEmpty())
        //assert(DbDriver.fetchOrders(1).isNotEmpty())
        assert(DbDriver.getItemTypes().isNotEmpty())
    }
}