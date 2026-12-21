package com.example.doordashtwo.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doordashtwo.ui.screens.navMenu.PageHome
import com.example.doordashtwo.ui.screens.navMenu.PageOrders
import com.example.doordashtwo.ui.screens.navMenu.PageProfile
import com.example.doordashtwo.ui.screens.navMenu.PageSearch
import com.example.doordashtwo.viewmodels.NavMenuViewModel
import com.example.doordashtwo.viewmodels.navPages.HomeViewModel
import com.example.doordashtwo.viewmodels.navPages.NavPageViewModel
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import com.example.doordashtwo.viewmodels.navPages.ProfileViewModel
import com.example.doordashtwo.viewmodels.navPages.SearchViewModel


@Preview(showBackground = true)
@Composable
fun NavMenu(vm: NavMenuViewModel = viewModel()) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = vm.snackbarHostState)
        },
        bottomBar = {
            NavigationBar {
                vm.navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = vm.selectedIndex.intValue == index,
                        onClick = { vm.selectedIndex.intValue = index },
                        icon = {
                            BadgedBox(
                                badge = { if(navItem.notifs>0) Badge(){ Text(text = navItem.notifs.toString()) }
                                }) {
                                Icon(
                                    imageVector = if(vm.selectedIndex.intValue == index)
                                        navItem.iconSelected else navItem.icon,
                                    contentDescription = "Icon"
                                )
                            }
                        },
                        label = { Text(text = navItem.label) }
                    )
                }
            }
        }
    ) {
        innerPadding ->
        val id: Int = vm.selectedIndex.intValue
        val mod: Modifier = Modifier.padding(innerPadding)
        val vmPage: NavPageViewModel = vm.navItemList[id]
        when (id) {
            0 -> PageHome(mod, vmPage as HomeViewModel)
            1 -> PageSearch(mod, vmPage as SearchViewModel)
            2 -> PageOrders(mod, vmPage as OrdersViewModel)
            3 -> PageProfile(mod, vmPage as ProfileViewModel)
        }
    }
}
