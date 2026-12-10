package com.example.doordashtwo

import com.example.doordashtwo.db_postgres.DbPostgres
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        val timeout: Int = 5
        assert(DbPostgres.use { connection -> connection.isValid(timeout) })

        return DbPostgres.use { connection ->
            connection.prepareStatement("SELECT * FROM images").use { ps ->
                //ps.setDouble(1, 50.0)
                ps.executeQuery().use { rs ->
                    while (rs.next()) {
                        println("${rs.getInt("id_image")}  ${rs.getString("img_path")}")
                    }
                }
            }
        }
    }
}