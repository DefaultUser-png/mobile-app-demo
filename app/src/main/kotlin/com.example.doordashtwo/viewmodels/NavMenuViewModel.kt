package com.example.doordashtwo.viewmodels

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.doordashtwo.viewmodels.navPages.HomeViewModel
import com.example.doordashtwo.viewmodels.navPages.NavPageViewModel
import com.example.doordashtwo.viewmodels.navPages.OrdersViewModel
import com.example.doordashtwo.viewmodels.navPages.ProfileViewModel
import com.example.doordashtwo.viewmodels.navPages.SearchViewModel

class NavMenuViewModel (
    val navItemList: List<NavPageViewModel>
): ViewModel() {
    var selectedIndex: MutableIntState = mutableIntStateOf(1)
}
