package com.example.doordashtwo.ui.screens.navMenu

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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.Order
import com.example.doordashtwo.data.SearchPlace
import com.example.doordashtwo.ui.components.ItemSheet
import com.example.doordashtwo.ui.components.getItemInfo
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


@Preview(showBackground = true)
@Composable
fun NavMenu(
    searchPlaces: SnapshotStateList<SearchPlace> = mutableStateListOf(),
    orders: SnapshotStateList<Order> = mutableStateListOf(),
) {
    val navItemList: List<MenuPage> = listOf(PageHome(), PageSearch(searchPlaces), PageOrders(orders), PageProfile())
    var selectedIndex by remember { mutableIntStateOf(1) }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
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
    ) {
        innerPadding -> navItemList[selectedIndex].PageContent(Modifier.padding(innerPadding))
    }
}
