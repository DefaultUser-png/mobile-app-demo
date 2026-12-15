package com.example.doordashtwo.navmenu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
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
import com.example.doordashtwo.ui.theme.AppTheme
import com.example.test.ic_chevron_right
import com.example.test.ic_logout


class PageProfile: MenuPage(
    label = "Profile",
    icon = ic_account_circle,
    iconSelected = ic_account_circle_fill,
    notifs = 0
) {

    @Composable
    override fun PageContent(modifier: Modifier) { ProfileScreen(modifier) }

    @Preview(showBackground = true)
    @Composable
    fun ProfileScreen(modifier: Modifier = Modifier) {
        AppTheme() {
            Surface(modifier = modifier) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 12.dp)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            modifier = Modifier.align(Alignment.CenterStart),
                            text = "My Profile",
                            style = MaterialTheme.typography.headlineSmall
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
                    Text(
                        modifier = Modifier.padding(bottom=4.dp),
                        text = "Account",
                        style = MaterialTheme.typography.bodyLargeEmphasized
                    )
                    BtnItem("My addresses", ic_location_on, "2 addresses")
                    BtnItem("Payment", ic_credit_card, "")
                    BtnItem("Favorite restaurants", ic_favorite, "4 favorites")

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 18.dp),
                        thickness = 2.dp
                    )
                    Text(
                        modifier = Modifier.padding(bottom=4.dp),
                        text = "Settings",
                        style = MaterialTheme.typography.bodyLargeEmphasized
                    )
                    BtnItem("Notifications", ic_notifications, "")
                    BtnItem("Language", ic_language, "English")
                    BtnItem("Help & Support", ic_help, "")
                    BtnItem("Logout", ic_logout, null, MaterialTheme.colorScheme.error)
                }
            }
        }
    }

    @Composable
    fun AccountBadge() {
        Row(
            modifier = Modifier.padding(start=12.dp, top=22.dp, bottom=28.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(end=18.dp)
                    .background(MaterialTheme.colorScheme.secondary, CircleShape)
            ) {
                Text(
                    text = "TU",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.surfaceDim
                )
            }
            Column() {
                Text(
                    text = "Test User",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "test@gmail.com",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "+000 000 00 000",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    @Composable
    fun BtnItem(text: String, icon: ImageVector, hint: String? = "", color: Color = MaterialTheme.colorScheme.onSurface) {
        Button(
            onClick = {},
            shape = RectangleShape,
            colors = ButtonColors(
                containerColor = Color.Transparent,
                contentColor = color,
                disabledContainerColor = Color.Transparent,
                disabledContentColor = color
            ),
            contentPadding = PaddingValues(vertical = 16.dp, horizontal = 2.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        modifier = Modifier.padding(start = 2.dp, end = 10.dp),
                        imageVector = icon,
                        contentDescription = null
                    );
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                if (hint != null) {
                    Row(
                        modifier = Modifier.align(Alignment.CenterEnd),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (hint.isNotEmpty()) Text(
                            text = hint,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Icon(
                            imageVector = ic_chevron_right,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}