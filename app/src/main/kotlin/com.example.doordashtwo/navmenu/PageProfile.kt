package com.example.doordashtwo.navmenu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.ui.icons.ic_account_circle
import com.example.doordashtwo.ui.icons.ic_account_circle_fill
import com.example.doordashtwo.ui.icons.ic_credit_card
import com.example.doordashtwo.ui.icons.ic_edit
import com.example.doordashtwo.ui.icons.ic_favorite
import com.example.doordashtwo.ui.icons.ic_help
import com.example.doordashtwo.ui.icons.ic_language
import com.example.doordashtwo.ui.icons.ic_location_on
import com.example.doordashtwo.ui.icons.ic_notifications
import com.example.test.ic_chevron_right
import com.example.test.ic_logout


class PageProfile(
    override val label: String = "Profile",
    override val icon: ImageVector = ic_account_circle,
    override val iconSelected: ImageVector = ic_account_circle_fill,
    override val notifs: Byte = 0
) : MenuPage {

    @Composable
    override fun PageContent(modifier: Modifier) {
        Column() {
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    modifier = Modifier.align(Alignment.CenterStart),
                    text = "My Profile"
                );
                IconButton(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    onClick = {}
                ) {
                    Icon(
                        imageVector = ic_edit,
                        contentDescription = null
                    )
                }
            };
            AccountBadge();
            Text("Account");
            BtnItem("My addresses", ic_location_on, "2 addresses")
            BtnItem("Payment", ic_credit_card, "")
            BtnItem("Favorite restaurants", ic_favorite, "4 favorites")

            HorizontalDivider(thickness = 2.dp)
            Text("Settings");
            BtnItem("Notifications", ic_notifications, "")
            BtnItem("Language", ic_language, "English")
            BtnItem("Help & Support", ic_help, "")
            BtnItem("Logout", ic_logout, null, Color.Red)
        }

    }

    @Composable
    fun AccountBadge() {
        Row() {
            Text(
                modifier = Modifier
                    .padding(16.dp)
                    .drawBehind {
                        drawCircle(
                            color = Color.Red,
                            radius = 52.0f
                        )
                    },
                text = "TU",
            )
            Column() {
                Text("Test User");
                Text("test@gmail.com");
                Text("+000 000 00 000")
            }
        }
    }

    @Composable
    fun BtnItem(text: String, icon: ImageVector, hint: String? = "", color: Color = Color.Black) {
        Button(
            onClick = {},
            shape = RectangleShape,
            colors = ButtonColors(
                containerColor = Color.Transparent,
                contentColor = color,
                disabledContainerColor = Color.Transparent,
                disabledContentColor = color
            )
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Row() {
                    Icon(
                        modifier = Modifier.padding(horizontal = 6.dp),
                        imageVector = icon,
                        contentDescription = null
                    );
                    Text(text);
                }
                if (hint != null) {
                    Row(modifier = Modifier.align(Alignment.CenterEnd)) {
                        if (hint.isNotEmpty()) Text(hint);
                        Icon(imageVector = ic_chevron_right, contentDescription = null);
                    }
                }
            }
        }
    }
}