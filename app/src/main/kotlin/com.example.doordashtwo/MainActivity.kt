package com.example.doordashtwo

import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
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
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCompositionContext
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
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
import com.example.doordashtwo.ui.screens.ScreenBasket
import com.example.doordashtwo.ui.screens.ScreenPlace
import com.example.doordashtwo.ui.theme.AppTheme
import com.example.doordashtwo.viewmodels.BasketViewModel
import com.example.doordashtwo.viewmodels.NavMenuViewModel
import com.example.doordashtwo.viewmodels.PlaceViewModel
import com.example.doordashtwo.viewmodels.SheetItemViewModel
import com.example.doordashtwo.viewmodels.navPages.HomeViewModel
import com.example.doordashtwo.viewmodels.navPages.NavPageViewModel
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import com.example.doordashtwo.viewmodels.navPages.ProfileViewModel
import com.example.doordashtwo.viewmodels.navPages.SearchViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import java.util.concurrent.Executors
import kotlin.time.Duration.Companion.milliseconds

val dbAvailable: MutableState<Boolean> = mutableStateOf(false)

class MainActivity : ComponentActivity() {
    private val executor = Executors.newSingleThreadExecutor()
    private val snackbarHostState: SnackbarHostState = SnackbarHostState()

    private val networkRequest = NetworkRequest.Builder()
        .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
        .addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
        .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
        .addTransportType(NetworkCapabilities.TRANSPORT_CELLULAR)
        .build()

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            executor.execute {
                try {
                    DbDriver.connect()
                    dbAvailable.value = true
                } catch (e: Exception) {
                    e.message?.let { Log.e("DbPostgres", it) }
                }
            }
        }

        override fun onCapabilitiesChanged(
            network: Network,
            networkCapabilities: NetworkCapabilities
        ) {
            val unmetered =
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
            if (!unmetered) {
                // Reduce data usage, or delay it until the network is unmetered.
            }
        }

        override fun onLost(network: Network) {
            dbAvailable.value = false
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {

        val connectivityManager = getSystemService(ConnectivityManager::class.java)
        connectivityManager.registerNetworkCallback(networkRequest, networkCallback)


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme() {
                val scope = rememberCoroutineScope()
                LaunchedEffect(dbAvailable.value) {
                    if(!dbAvailable.value) {
                        scope.launch {
                            delay(2000.milliseconds)
                            if(!dbAvailable.value)
                                snackbarHostState.showSnackbar("Network connection lost")
                        }
                    }
                }

                val navController = rememberNavController()

                val vmBasket: BasketViewModel = viewModel {
                    BasketViewModel(
                        onBackClick = { navController.popBackStack() },
                        onProceedSuccess = { navController.popBackStack() }
                    )
                }
                val vmSheetItem: SheetItemViewModel = viewModel {
                    SheetItemViewModel(
                        onAdd = vmBasket::addItems
                    )
                }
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
                val vmNavMenu: NavMenuViewModel = viewModel {
                    NavMenuViewModel(
                        navItemList = navItemList,
                        snackbarHostState = snackbarHostState,
                        onBasketClick = { navController.navigate(NavToBasket) }
                    )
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
                        NavMenu(vmNavMenu, vmBasket.items.size)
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
                    composable<NavToBasket> {
                        //val args = it.toRoute<NavToBasket>()
                        ScreenBasket(vmBasket)
                    }
                }

                ItemSheet(vmSheetItem)
            }
        }
    }


    override fun onStart() {
        super.onStart()
        val connectivityManager = getSystemService(ConnectivityManager::class.java)
        connectivityManager.registerNetworkCallback(networkRequest, networkCallback)
    }

    override fun onStop() {
        super.onStop()
        getSystemService(ConnectivityManager::class.java).unregisterNetworkCallback(networkCallback)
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

@Serializable
object NavToBasket