package com.example.doordashtwo.navmenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.R
import com.example.doordashtwo.db_postgres.DbPostgres
import com.example.doordashtwo.ui.icons.ic_close
import com.example.doordashtwo.ui.icons.ic_moped_package
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_star_fill
import com.example.doordashtwo.ui.icons.ic_tune
import com.example.doordashtwo.ui.theme.AppTheme
import kotlinx.serialization.json.Json
import kotlin.Int
import kotlin.String
import kotlin.use

class PageSearch: MenuPage (
    "Search",
    ic_search,
    ic_search,
    0
) {
    @Composable
    override fun PageContent(modifier: Modifier) { SearchScreen(modifier) }


    val places: List<MatchPlace> = listOf()

    data class MatchItem (
        val id: Int,
        val name: String,
        val price: Int,
        val discount: Byte,
        val tagId: Int,
        val imageLink: String,
        val imageBitmap: ImageBitmap?
    )

    data class MatchPlace (
        val id: Int,
        val name: String,
        val address: String,
        val imageLink: String,
        val imageBitmap: ImageBitmap?,
        val currency: String,
        val estCost: Int,
        val estTimeMin: Int,
        val estTimeMax: Int,
        val estStars: Int,
        val estRates: Int,
        val items: List<MatchItem>
    )

    enum class FoodLabel(val text: String, val color: Color) {
        NONE("", Color.Transparent),
        NEW("New", Color.Yellow),
        LIMITED("Limited", Color.Yellow),
        POPULAR("Popular", Color.Yellow)
    }


    fun placeholderPlace(): MatchPlace {
        val item: MatchItem = MatchItem(
            id = 1,
            name = "Food",
            price = 2055,
            discount = 25,
            tagId = FoodLabel.NEW.ordinal,
            imageLink = "",
            imageBitmap = null,

        )
        return MatchPlace(
            id = 1,
            name = "Restaurant",
            address = "Address",
            imageLink = "",
            imageBitmap = null,
            currency = "Eur",
            estCost = 399,
            estTimeMin = 30,
            estTimeMax = 50,
            estStars = 48,
            estRates = 8605,
            items = listOf(item, item, item, item, item, item, item)
        )
    }



    @Preview(showBackground = true)
    @Composable
    fun SearchScreen(modifier: Modifier = Modifier) {
        AppTheme() {
            Surface(modifier = modifier) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    TextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                            .height(48.dp),
                        contentPadding = PaddingValues(top = 10.dp),
                        state = rememberTextFieldState(),
                        leadingIcon = {
                            Icon(imageVector = ic_search, contentDescription = null)
                        },
                        placeholder = { Text("Search") },
                        trailingIcon = {
                            IconButton(onClick = {}) {
                                Icon(imageVector = ic_tune, contentDescription = null);
                            }
                        },
                        shape = RoundedCornerShape(8.dp),
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )
                    PullToRefreshBox(
                        isRefreshing = false,
                        onRefresh = {}
                    ) {
                        LazyColumn() {
                            items(1) {
                                Text(
                                    modifier = Modifier.padding(top = 8.dp, bottom = 16.dp),
                                    text = "86 results",
                                    style = MaterialTheme.typography.headlineSmall
                                )
                            }
                            items(5) { index ->
                                CompPlace()
                            }
                        }
                    }
                }
            }
        }
    }



    @Preview(showBackground = true)
    @Composable
    fun CompPlace(place: MatchPlace = placeholderPlace()) {
        Column() {
            Row(modifier=Modifier.padding(bottom=8.dp)) {
                if (place.imageBitmap == null) {
                    Image(
                        //bitmap = match.logo,
                        painter = painterResource(R.drawable.logo_hesburger),
                        contentDescription = null,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
                Column(modifier=Modifier.padding(start=8.dp)) {
                    Text(place.name)
                    Row() {
                        Icon(imageVector = ic_moped_package, contentDescription = null)
                        Text(place.estCost.toString() + place.currency)
                        Icon(imageVector = ic_schedule, contentDescription = null)
                        Text(place.estTimeMin.toString() + "-" + place.estTimeMax.toString() + "min")
                        Icon(imageVector = ic_star_fill, contentDescription = null)
                        Text(place.estStars.toString() + "(" + place.estRates.toString() + ")")
                    }
                }
            }
            LazyRow() {
                items(10) { index ->
                    CompItem(place.items[index], place.currency)
                }
            }
        }
    }

    @Composable
    fun CompItem(item: MatchItem, currency: String) {
        Column (modifier = Modifier.padding(bottom=24.dp, end=12.dp)) {
            if (item.imageBitmap == null) {
                Box() {
                    Image(
                        modifier = Modifier
                            .size(144.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        //bitmap = match.image,
                        painter = painterResource(R.drawable.logo_hesburger),
                        contentDescription = null,
                    )
                    Column(modifier = Modifier.padding(start=4.dp, top=4.dp)) {
                        if(item.tagId > 0)
                            CompItemTag(
                                FoodLabel.entries[item.tagId].text,
                                FoodLabel.entries[item.tagId].color,
                                Color.DarkGray
                            )
                        if(item.discount != 0.toByte()) {
                            CompItemTag("-" + item.discount.toString() + "%", Color.Red)
                        }
                    }
                }
            }
            Text(
                text = item.name
            )
            if(item.discount != 0.toByte()) {
                Row() {
                    Text(
                        modifier = Modifier.padding(end=4.dp),
                        text = (item.price * (100-item.discount) / 100).toString() + currency,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                    Text(
                        modifier = Modifier.padding(top=2.dp),
                        text = item.price.toString() + currency,
                        style = TextStyle(textDecoration = TextDecoration.LineThrough),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                }
            } else {
                Text(item.price.toString() + currency)
            }

        }
    }


    @Composable
    fun CompItemTag(text: String, colorBg: Color, colorText: Color = Color.White) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.background(colorBg, RoundedCornerShape(4.dp))
        ) {
            Text(
                text = text,
                color = colorText,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }



}


