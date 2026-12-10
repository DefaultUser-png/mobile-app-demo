package com.example.doordashtwo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.doordashtwo.navmenu.MainScreen
import com.example.doordashtwo.ui.theme.ThemeMain
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThemeMain() {
                MainScreen()

            }
        }
    }
}