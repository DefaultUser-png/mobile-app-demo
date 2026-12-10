package com.example.doordashtwo.db_postgres

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.json.JSONObject
import java.io.BufferedReader
import java.io.File

object DbPostgres {
    private val dataSource: HikariDataSource by lazy {
        val bufferedReader: BufferedReader = File("src/main/kotlin/com.example.doordashtwo/db_postgres/dbconfig.json").bufferedReader()
        val inputString = bufferedReader.use { it.readText() }
        val dbConfig = JSONObject( inputString )

        val config = HikariConfig().apply {
            jdbcUrl = buildString {
                val host = dbConfig["DB_HOST"]
                val port = dbConfig["DB_PORT"]
                val db   = dbConfig["DB_NAME"]
                append("jdbc:postgresql://$host:$port/$db")
                append("?sslmode=prefer")           // prefer SSL if available
                append("&currentSchema=public")     // default schema
                append("&ApplicationName=MyKotlinApp")  // app name for pg_stat_activity
            }
            driverClassName = "org.postgresql.Driver"
            username = dbConfig["USR_NAME"] as String?
            password = dbConfig["USR_PASS"] as String?

            // Pool configuration
            minimumIdle = 2
            maximumPoolSize = 10
            idleTimeout = 300_000
            connectionTimeout = 30_000
            maxLifetime = 1_800_000
            poolName = "PG-Pool"
            connectionTestQuery = "SELECT 1"

            // PostgreSQL-specific optimizations
            addDataSourceProperty("prepareThreshold", "5")       // prepared statement threshold
            addDataSourceProperty("preparedStatementCacheQueries", "256")
            addDataSourceProperty("cachePrepStmts", "true")
        }
        HikariDataSource(config)
    }

    fun <T> use(block: (java.sql.Connection) -> T): T =
        dataSource.connection.use(block)

    val ds get() = dataSource  // for Exposed

    fun close() { if (!dataSource.isClosed) dataSource.close() }
}