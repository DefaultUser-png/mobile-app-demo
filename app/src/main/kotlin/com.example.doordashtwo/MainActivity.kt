package com.example.doordashtwo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.ui.screens.ItemSheet
import com.example.doordashtwo.ui.screens.NavMenu
import com.example.doordashtwo.ui.theme.AppTheme
import com.example.doordashtwo.viewmodels.NavMenuViewModel
import com.example.doordashtwo.viewmodels.SheetItemViewModel
import com.example.doordashtwo.viewmodels.navPages.HomeViewModel
import com.example.doordashtwo.viewmodels.navPages.NavPageViewModel
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import com.example.doordashtwo.viewmodels.navPages.ProfileViewModel
import com.example.doordashtwo.viewmodels.navPages.SearchViewModel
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

                val vmSheetItem: SheetItemViewModel = viewModel()
                val navItemList: List<NavPageViewModel> = listOf(
                    viewModel<HomeViewModel>(),
                    viewModel<SearchViewModel> {
                        SearchViewModel(onItemClick = vmSheetItem::showSheet)
                    },
                    viewModel<OrdersViewModel>(),
                    viewModel<ProfileViewModel>()
                )
                val vmNavMenu: NavMenuViewModel = viewModel() {
                    NavMenuViewModel(navItemList)
                }


                NavHost(
                    navController = navController,
                    startDestination = ScreenNavbar
                ) {
                    composable<ScreenNavbar> {
                        NavMenu(vmNavMenu)
                    }
                    composable<ScreenPlace> {
                        val args = it.toRoute<ScreenPlace>()

                    }
                    composable<ScreenPlaceExtra> {
                        val args = it.toRoute<ScreenPlaceExtra>()
                    }
                }

                ItemSheet(vmSheetItem)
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
