package com.example.doordashtwo.viewmodels.navPages

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel


open class NavPageViewModel (
    val label: String = "",
    val icon: ImageVector,
    val iconSelected: ImageVector,
    val notifs: Byte = 0
    //val content: @Composable (Modifier) -> Unit
): ViewModel()