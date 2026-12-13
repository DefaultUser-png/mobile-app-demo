package com.example.doordashtwo.navmenu

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.example.doordashtwo.ui.icons.ic_account_circle
import com.example.doordashtwo.ui.icons.ic_account_circle_fill
import com.example.doordashtwo.ui.icons.ic_home
import com.example.doordashtwo.ui.icons.ic_home_fill
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_shopping_bag
import com.example.doordashtwo.ui.icons.ic_shopping_bag_fill
import com.example.doordashtwo.ui.theme.AppTheme


open class MenuPage (
    val label: String = "",
    val icon: ImageVector,
    val iconSelected: ImageVector,
    val notifs: Byte = 0
    ) {
    @Composable
    open fun PageContent(modifier: Modifier = Modifier) {
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun MainScreen() {
    val navItemList: List<MenuPage> = listOf(PageHome(), PageSearch(), PageOrders(), PageProfile())
    var selectedIndex by remember { mutableIntStateOf(1) }
    AppTheme() {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                NavigationBar {
                    navItemList.forEachIndexed { index, navItem ->
                        NavigationBarItem(
                            selected =  selectedIndex == index,
                            onClick = { selectedIndex = index },
                            icon = {
                                BadgedBox(
                                    badge = { if(navItem.notifs>0) Badge(){ Text(text = navItem.notifs.toString()) }
                                    }) {
                                    Icon(
                                        imageVector = if(selectedIndex == index) navItem.iconSelected else navItem.icon,
                                        contentDescription = "Icon"
                                    )
                                }
                            },
                            label = { Text(text = navItem.label) }
                        )
                    }
                }
            }
        ) { innerPadding -> navItemList[selectedIndex].PageContent(Modifier.padding(innerPadding)) }
    }
}
