package com.example.doordashtwo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Order
import com.example.doordashtwo.data.SearchPlace
import com.example.doordashtwo.ui.components.ItemSheet
import com.example.doordashtwo.ui.components.getItemInfo
import com.example.doordashtwo.ui.components.showSheet
import com.example.doordashtwo.ui.screens.navMenu.NavMenu
import com.example.doordashtwo.ui.theme.AppTheme
import kotlinx.serialization.Serializable
import java.util.concurrent.Executors

private val myExecutor = Executors.newSingleThreadExecutor()

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        myExecutor.execute {
            try {
                DbDriver.connect()
            } catch (e: Exception) {
                e.message?.let { Log.e("DbPostgres", it) }
            }
        }

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme() {
                val navController = rememberNavController()

                val searchPlaces = remember { mutableStateListOf<SearchPlace>() }
                val orders = remember { mutableStateListOf<Order>() }


                NavHost(
                    navController = navController,
                    startDestination = ScreenNavbar
                ) {
                    composable<ScreenNavbar> {
                        NavMenu(searchPlaces, orders)
                    }
                    composable<ScreenPlace> {
                        val args = it.toRoute<ScreenPlace>()

                    }
                    composable<ScreenPlaceExtra> {
                        val args = it.toRoute<ScreenPlaceExtra>()
                    }
                }

                ItemSheet()
            }
        }
    }
}







/*
    23:34 // 18.12.2026

    I can't believe Android people say this is the best
    implementation of navigation they had in years.
    What do you mean there was something *worse* before this?
 */

@Serializable
object ScreenLogin

@Serializable
object ScreenNavbar

@Serializable
data class ScreenPlace(
    val placeId: Int
)

@Serializable
data class ScreenPlaceExtra(
    val placeId: Int
)
