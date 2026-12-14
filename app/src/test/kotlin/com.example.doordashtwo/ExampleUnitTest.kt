package com.example.doordashtwo

import com.example.doordashtwo.db_postgres.DbPostgres
import org.junit.Test

import org.junit.Assert.*
import kotlin.concurrent.thread

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assert(DbPostgres.isValid())
        println(DbPostgres.fetchOrders("Pizza"))
        println(DbPostgres.fetchOrders("cheze"))
    }
}