package com.example.doordashtwo.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
import com.example.test.ic_shopping_cart


@Preview(showBackground = true)
@Composable
fun NavMenu(
    vm: NavMenuViewModel = viewModel{
        NavMenuViewModel(
            navItemList = listOf(
                HomeViewModel()
            ),
            selectedIndex = mutableIntStateOf(0)
        )
    },
    basketSize: Int = 1
) {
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
        val vmPage: NavPageViewModel = vm.navItemList[id]
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (id) {
                0 -> PageHome(vm = vmPage as HomeViewModel)
                1 -> PageSearch(vm = vmPage as SearchViewModel)
                2 -> PageOrders(vm = vmPage as OrdersViewModel)
                3 -> PageProfile(vm = vmPage as ProfileViewModel)
            }
            if(basketSize>0) {
                BadgedBox(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(bottom = 12.dp, end = 12.dp),
                    badge = {
                        Badge(
                            modifier = Modifier.size(22.dp)
                        ) {
                            val text: String
                            if(basketSize > 9) text = "9+"
                            else text = basketSize.toString()
                            Text(text)
                        }
                    }
                ) {
                    IconButton(
                        modifier = Modifier.size(60.dp),
                        onClick = vm.onBasketClick,
                        colors = IconButtonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            disabledContainerColor = MaterialTheme.colorScheme.surface,
                            disabledContentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Icon(
                            modifier = Modifier.size(36.dp),
                            imageVector = ic_shopping_cart,
                            contentDescription = null
                        )
                    }
                }
            }
        }

    }
}
