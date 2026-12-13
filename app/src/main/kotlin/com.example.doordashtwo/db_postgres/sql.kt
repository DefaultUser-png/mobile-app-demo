package com.example.doordashtwo.db_postgres

import kotlinx.serialization.json.Json
import org.jetbrains.kotlinx.dataframe.AnyFrame
import org.jetbrains.kotlinx.dataframe.DataFrame
import org.jetbrains.kotlinx.dataframe.io.DbConnectionConfig
import org.jetbrains.kotlinx.dataframe.io.readSqlQuery
import org.json.JSONObject
import org.postgresql.jdbc.PgResultSet
import java.io.BufferedReader
import java.io.File
import java.sql.Connection
import java.sql.DriverManager
import java.sql.PreparedStatement
import java.sql.ResultSet


object DbPostgres {
    private val connection: Connection by lazy {
        val bufferedReader: BufferedReader =
            File("src/main/kotlin/com.example.doordashtwo/db_postgres/dbconfig.json").bufferedReader()
        val inputString = bufferedReader.use { it.readText() }
        val inputJson = JSONObject(inputString)

        val host = inputJson["DB_HOST"]
        val port = inputJson["DB_PORT"]
        val db = inputJson["DB_NAME"]

        DriverManager.getConnection(
            "jdbc:postgresql://$host:$port/$db" +
                    "?sslmode=prefer" +               // prefer SSL if available
                    "&currentSchema=public" +         // default schema
                    "&ApplicationName=MyKotlinApp",  // app name for pg_stat_activity
            inputJson["USR_NAME"] as String,
            inputJson["USR_PASS"] as String
        )
    }

    // 01:14 // December 13th, 2026
    // YOU CAN'T RUN POSTGRES FUNCTIONS WITHOUT QUERYING A SELECT.
    // God be damned if "No selects in code" also meant "functions/procedures don't cut it".
    // I'm NOT abstracting this any further by learning REST API's or doing a server app.
    fun fetchOrders(keyword: String): String? {
        val query: PreparedStatement = connection.prepareStatement("SELECT get_search('$keyword')")
        val result: PgResultSet = query.executeQuery() as PgResultSet
        result.next()
        return result.getString(1)
    }
}