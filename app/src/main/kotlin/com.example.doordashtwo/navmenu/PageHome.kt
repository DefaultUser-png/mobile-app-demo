package com.example.doordashtwo.navmenu

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.modifier.ModifierLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.doordashtwo.ui.icons.ic_home
import com.example.doordashtwo.ui.icons.ic_home_fill
import kotlin.reflect.KClass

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
