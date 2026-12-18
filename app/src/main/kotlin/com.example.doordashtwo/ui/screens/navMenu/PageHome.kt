package com.example.doordashtwo.ui.screens.navMenu

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.doordashtwo.ui.icons.ic_home
import com.example.doordashtwo.ui.icons.ic_home_fill

class PageHome: MenuPage (
    "Home",
    ic_home,
    ic_home_fill,
    0
) {
    @Composable
    override fun PageContent(modifier: Modifier) {
        Text("Test")
    }
}
