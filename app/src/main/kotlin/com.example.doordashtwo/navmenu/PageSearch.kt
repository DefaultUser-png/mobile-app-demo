package com.example.doordashtwo.navmenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.R
import com.example.doordashtwo.db_postgres.DbPostgres
import com.example.doordashtwo.ui.icons.ic_moped_package
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_star_fill
import com.example.doordashtwo.ui.icons.ic_tune
import com.example.doordashtwo.ui.theme.AppTheme
import org.jetbrains.kotlinx.dataframe.api.div
import org.json.JSONArray
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode
import java.net.URL
import java.text.DecimalFormat
import kotlin.Int
import kotlin.String
import kotlin.math.max
import kotlin.math.round

class PageSearch: MenuPage (
    "Search",
    ic_search,
    ic_search,
    0
) {
    @Composable
    override fun PageContent(modifier: Modifier) { SearchScreen(modifier) }

    /*
        02:23 // 14.12.2026

        No, no, no, you don't get it. This drives me insane.
        Is it really optimal to 'just read it as BigDecimal', only to convert it back to String
    and bash my head against the same issue with 2-digit inconsistencies? I've done it. But there's
    a DecimalFormat class, it has to be the one!!!!!!! No, didn't work either. How crazy is it of an
    ask to format an Integer as Decimal?
        I am crazy. I live in a digital bubble where people tell you with a straight face to use a Double for
    currency representation. I've wasted my entire day trying to setup a server and I failed. My teammates didn't
    prepare anything in 11 days. My ignorance left me with nothing but a hurt ego and hand-crafted scat.
        Fuck this. Manual Int to Decimal string conversion.
    */
    fun formatDec(integer: Int, digits: Int = 2): String {
        val output: String = integer.toString().padStart(digits + 1, '0')
        val len: Int = output.length
        return output.substring(0, len-digits) + "." + output.substring(len-digits, len)
    }

    data class MatchItem (
        val id: Int,
        val name: String,
        val price: Int,
        val discount: Byte,
        val tagId: Byte,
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

    fun getResults(list: SnapshotStateList<MatchPlace>) {
        list.clear()
        val json: String
        if (DbPostgres.isValid()) {
            json = DbPostgres.fetchOrders("Pepper")
        } else {
            val url: URL = javaClass.getResource("/example_search.json") ?: URL("")
            json = url.readText()
        }
        val placesArr: JSONArray = JSONArray(json)
        (0 until placesArr.length()).forEach { x ->
            val placeStr: JSONObject = placesArr.getJSONObject(x)

            // Figure out how to resize it
            val items: MutableList<MatchItem> = mutableListOf()
            val itemsArr = placeStr.getJSONArray("items")
            (0 until itemsArr.length()).forEach { y ->
                val itemStr: JSONObject = itemsArr.getJSONObject(y)
                items.add(
                    MatchItem(
                        id = itemStr.getInt("id"),
                        name = itemStr.getString("name"),
                        price = itemStr.getInt("price"),
                        discount = itemStr.optInt("discount", 0).toByte(),
                        tagId = itemStr.getInt("tag_id").toByte(),
                        imageLink = itemStr.getString("image"),
                        imageBitmap = null,
                    )
                )
            }

            list.add(
                MatchPlace(
                    id = placeStr.getInt("id"),
                    name = placeStr.getString("name"),
                    address = placeStr.getString("address"),
                    imageLink = placeStr.getString("image"),
                    imageBitmap = null,
                    currency = placeStr.getString("currency"),
                    estCost = 399,
                    estTimeMin = 30,
                    estTimeMax = 50,
                    estStars = 48,
                    estRates = 8605,
                    items = items
                )
            )
        }
    }



    fun placeholderPlace(): MatchPlace {
        val item: MatchItem = MatchItem(
            id = 1,
            name = "Food",
            price = 2075,
            discount = 30,
            tagId = FoodLabel.NEW.ordinal.toByte(),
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
        //val placesState = remember { places.toMutableStateList() }
        val places = remember { mutableStateListOf(placeholderPlace()) }

        AppTheme() {
            Surface(modifier = modifier) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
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
                        onRefresh = { getResults(places) }
                    ) {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(1) {
                                Text(
                                    modifier = Modifier.padding(top = 8.dp, bottom = 16.dp),
                                    text = "86 results",
                                    style = MaterialTheme.typography.headlineSmall
                                )
                            }
                            items(places.size) { index -> CompPlace(places[index]) }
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
                        Text(formatDec(place.estCost) + place.currency)
                        Icon(imageVector = ic_schedule, contentDescription = null)
                        Text(place.estTimeMin.toString() + "-" + place.estTimeMax.toString() + "min")
                        Icon(imageVector = ic_star_fill, contentDescription = null)
                        Text(formatDec(place.estStars, 1) + "(${place.estRates})")
                    }
                }
            }
            LazyRow() {
                items(place.items.size) { index ->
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
                                FoodLabel.entries[item.tagId.toInt()].text,
                                FoodLabel.entries[item.tagId.toInt()].color,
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
                    val multiBy: Int = 100-item.discount
                    Text(
                        modifier = Modifier.padding(end=4.dp),
                        text = formatDec(ceilDiv(item.price * multiBy, 100)) + currency,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                    Text(
                        modifier = Modifier.padding(top=2.dp),
                        text = formatDec(item.price) + currency,
                        style = TextStyle(textDecoration = TextDecoration.LineThrough),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                }
            } else {
                Text(formatDec(item.price) + currency)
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


