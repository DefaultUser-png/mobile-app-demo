package com.example.doordashtwo.common

import org.json.JSONObject
import java.net.URL
import java.sql.CallableStatement
import java.sql.Connection
import java.sql.DriverManager
import java.sql.PreparedStatement
import java.sql.ResultSet


/*
    ALL functions defined in this class BLOCK their thread!!!
    Running any of them on the main thread outside unit tests will CRASH
    the application!
 */
object DbDriver {
    val enabled: Boolean = true
    private var connection: Connection? = null

    fun connect() {

        val url: URL = javaClass.getResource("/dbconfig.json") ?: URL("")
        val dbConfig: JSONObject = JSONObject(url.readText())

        val host: String = dbConfig.optString("DB_HOST", "")
        val port: String = dbConfig.optString("DB_PORT", "")
        val db: String = dbConfig.optString("DB_NAME", "")

        connection = DriverManager.getConnection(
            "jdbc:postgresql://$host:$port/$db" +
                    "?sslmode=prefer" +               // prefer SSL if available
                    "&currentSchema=public" +         // default schema
                    "&ApplicationName=MyKotlinApp",  // app name for pg_stat_activity
            dbConfig.optString("USR_NAME", ""),
            dbConfig.optString("USR_PASS", "")
        )
    }

    fun isValid(): Boolean {
        return connection?.isValid(4) ?: false
    }

    // Functions are more appropriate since we only fetch a single string and don't perform any modifications
    private fun execFunc(function: String): String {
        if(connection == null) return ""
        // Why are we screaming
        val query: PreparedStatement = connection!!.prepareCall("SELECT $function")
        val result: ResultSet = query.executeQuery(); result.next()
        return result.getString(1) ?: ""
    }

    private fun execProc(procedure: String, args: List<String>) {
        if(connection == null) return
        val statement: CallableStatement = connection!!.prepareCall("CALL $procedure")
        for(id: Int in 1..args.size) {
            statement.setString(id, args[id-1])
        }
        statement.execute()
    }

    fun getSearch(keyword: String): String {
        return execFunc("get_search('$keyword')")
    }

    fun getItem(id: Int): String {
        return execFunc("get_item($id)")
    }

    fun getItemTypes(): String {
        return execFunc("get_item_types()")
    }

    fun getPlace(id: Int): String {
        return execFunc("get_place($id)")
    }

    fun getOrders(userId: Int): String {
        return execFunc("get_orders($userId)")
    }

    fun postOrder(order: String) {
        execProc("post_order(?)", listOf(order))
    }
}