package com.example.doordashtwo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.ui.unit.IntSize
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.DefaultNavTransitions
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.ui.screens.ItemSheet
import com.example.doordashtwo.ui.screens.NavMenu
import com.example.doordashtwo.ui.screens.ScreenPlace
import com.example.doordashtwo.ui.theme.AppTheme
import com.example.doordashtwo.viewmodels.NavMenuViewModel
import com.example.doordashtwo.viewmodels.PlaceViewModel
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
                        SearchViewModel(
                            onItemClick = vmSheetItem::showSheet,
                            onPlaceClick = { id: Int -> navController.navigate(NavToPlace(id)) }
                        )
                    },
                    viewModel<OrdersViewModel>(),
                    viewModel<ProfileViewModel>()
                )
                val vmNavMenu: NavMenuViewModel = viewModel() {
                    NavMenuViewModel(navItemList)
                }


                NavHost(
                    navController = navController,
                    startDestination = NavToNavbar,
                    enterTransition = {
                        slideInHorizontally { it }
                    },
                    exitTransition = {
                        slideOutHorizontally { -it }
                    }
                ) {
                    composable<NavToNavbar> {
                        NavMenu(vmNavMenu)
                    }
                    composable<NavToPlace> {
                        val args = it.toRoute<NavToPlace>()
                        val vmPlace: PlaceViewModel = viewModel {
                            PlaceViewModel(
                                placeId = args.placeId,
                                onItemClick = vmSheetItem::showSheet,
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        ScreenPlace(vmPlace)
                    }
                    composable<NavToPlaceExtra> {
                        val args = it.toRoute<NavToPlaceExtra>()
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
object NavToLogin

@Serializable
object NavToNavbar

@Serializable
data class NavToPlace(
    val placeId: Int
)

@Serializable
data class NavToPlaceExtra(
    val placeId: Int
)
