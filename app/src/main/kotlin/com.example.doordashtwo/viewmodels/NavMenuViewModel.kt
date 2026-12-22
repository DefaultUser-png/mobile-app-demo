package com.example.doordashtwo.viewmodels

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.doordashtwo.viewmodels.navPages.HomeViewModel
import com.example.doordashtwo.viewmodels.navPages.NavPageViewModel
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import com.example.doordashtwo.viewmodels.navPages.ProfileViewModel
import com.example.doordashtwo.viewmodels.navPages.SearchViewModel

class NavMenuViewModel (
    val navItemList: List<NavPageViewModel>,
    val snackbarHostState: SnackbarHostState = SnackbarHostState(),
    val selectedIndex: MutableIntState = mutableIntStateOf(1),
    val onBasketClick: () -> Unit = {}
): ViewModel()
