package com.example.doordashtwo.viewmodels.navPages

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.doordashtwo.ui.icons.ic_home
import com.example.doordashtwo.ui.icons.ic_home_fill
import com.example.doordashtwo.ui.screens.navMenu.PageHome

class HomeViewModel(
    label: String = "Home",
    icon: ImageVector = ic_home,
    iconSelected: ImageVector = ic_home_fill,
    notifs: Byte = 0
): NavPageViewModel (
    label,
    icon,
    iconSelected,
    notifs
)
