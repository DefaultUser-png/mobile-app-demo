package com.example.doordashtwo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.doordashtwo.db_postgres.DbPostgres
import com.example.doordashtwo.navmenu.MainScreen
import com.example.doordashtwo.ui.theme.AppTheme
import java.util.concurrent.Executors

private val myExecutor = Executors.newSingleThreadExecutor()

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        myExecutor.execute {
            try {
                DbPostgres.connect()
            } catch (e: Exception) {
                e.message?.let { Log.e("DbPostgres", it) }
            }
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme() {
                MainScreen()

            }
        }
    }
}