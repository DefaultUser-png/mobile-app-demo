package com.example.doordashtwo.navmenu

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.doordashtwo.ui.icons.ic_home
import com.example.doordashtwo.ui.icons.ic_home_fill

class PageHome(
    override val label: String = "Home",
    override val icon: ImageVector = ic_home,
    override val iconSelected: ImageVector = ic_home_fill,
    override val notifs: Byte = 0
) : MenuPage {

    @Composable
    override fun PageContent(modifier: Modifier) {
        Text("Test")
    }
}