package com.example.doordashtwo.viewmodels.navPages

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel


open class NavPageViewModel (
    val label: String = "",
    val icon: ImageVector,
    val iconSelected: ImageVector,
    val notifs: Byte = 0
): ViewModel()