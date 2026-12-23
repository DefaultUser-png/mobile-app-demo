package com.example.doordashtwo.viewmodels

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel
import com.example.doordashtwo.viewmodels.navPages.NavPageViewModel

class NavMenuViewModel (
    val navItemList: List<NavPageViewModel>,
    val snackbarHostState: SnackbarHostState = SnackbarHostState(),
    val selectedIndex: MutableIntState = mutableIntStateOf(1),
    val onBasketClick: () -> Unit = {}
): ViewModel()
