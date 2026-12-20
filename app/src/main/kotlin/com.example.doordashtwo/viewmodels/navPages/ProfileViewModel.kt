package com.example.doordashtwo.viewmodels.navPages

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.doordashtwo.ui.icons.ic_account_circle
import com.example.doordashtwo.ui.icons.ic_account_circle_fill
import com.example.doordashtwo.ui.screens.navMenu.PageProfile
import com.example.doordashtwo.ui.screens.navMenu.PageSearch

class ProfileViewModel(
    label: String = "Profile",
    icon: ImageVector = ic_account_circle,
    iconSelected: ImageVector = ic_account_circle_fill,
    notifs: Byte = 0
): NavPageViewModel (
    label,
    icon,
    iconSelected,
    notifs
)
