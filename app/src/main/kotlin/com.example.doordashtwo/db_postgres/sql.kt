package com.example.doordashtwo.db_postgres

import android.system.ErrnoException
import android.util.Log
import org.json.JSONException
import org.json.JSONObject
import org.postgresql.jdbc.PgResultSet
import java.io.BufferedReader
import java.io.File
import java.io.IOException
import java.net.URL
import java.sql.Connection
import java.sql.DriverManager
import java.sql.PreparedStatement
import java.sql.SQLException


object DbPostgres {
    private var connection: Connection? = null

    init { connect() }

    fun connect() {
        try {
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
        } catch (e: Exception) {
            e.message?.let { Log.e("DbPostgres",it) }
        }
    }

    fun isValid(): Boolean {
        return connection?.isValid(4) ?: false
    }

    fun test() {

    }

    // Functions are more appropriate since we only fetch a single string and don't perform any modifications
    fun fetchOrders(keyword: String): String {
        if(connection == null) return ""
        // Why are we screaming
        val query: PreparedStatement = connection!!.prepareCall("SELECT get_search('$keyword')")
        val result: PgResultSet = query.executeQuery() as PgResultSet
        result.next()
        return result.getString(1) ?: ""
    }
}