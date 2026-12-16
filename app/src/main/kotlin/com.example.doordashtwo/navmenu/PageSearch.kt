package com.example.doordashtwo.navmenu

import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.doordashtwo.R
import com.example.doordashtwo.db_postgres.DbPostgres
import com.example.doordashtwo.ui.icons.ic_moped_package
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_star_fill
import com.example.doordashtwo.ui.icons.ic_tune
import com.example.doordashtwo.ui.theme.AppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import org.jetbrains.annotations.Async
import org.json.JSONArray
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.net.URL
import java.util.concurrent.Executors
import kotlin.Int
import kotlin.String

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

        02:11 // 15.12.2026
        I should've just vibecoded all this
    */
    fun formatDec(integer: Int, digits: Int = 2): String {
        val output: String = integer.toString().padStart(digits + 1, '0')
        val len: Int = output.length
        return output.substring(0, len-digits) + "." + output.substring(len-digits, len)
    }



    private val myExecutor = Executors.newSingleThreadExecutor()
    private val myHandler = Handler(Looper.getMainLooper())

    data class MatchItem (
        val id: Int,
        val name: String,
        val price: Int,
        val discount: Byte,
        val tagId: Byte,
        val imageLink: String
    )

    data class MatchPlace (
        val id: Int,
        val name: String,
        val address: String,
        val imageLink: String,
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
        POPULAR("Popular", Color.Yellow),
        NEW("New", Color.Yellow),
        LIMITED("Limited", Color.Yellow)

    }


    fun getResults(list: SnapshotStateList<MatchPlace>) {
        myExecutor.execute {
            val json: String
            if (!DbPostgres.isValid()) {
                val url: URL = javaClass.getResource("/example_search.json") ?: URL("")
                json = url.readText()
            } else {
                json = DbPostgres.fetchSearch("Pepper")
            }


            myHandler.post {
                list.clear()
                val placesArr = JSONArray(json)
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
                                imageLink = itemStr.getString("image")
                            )
                        )
                    }

                    list.add(
                        MatchPlace(
                            id = placeStr.getInt("id"),
                            name = placeStr.getString("name"),
                            address = placeStr.getString("address"),
                            imageLink = placeStr.getString("image"),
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
        }
    }



    fun placeholderPlace(): MatchPlace {
        val item = MatchItem(
            id = 1,
            name = "Food",
            price = 2075,
            discount = 30,
            tagId = FoodLabel.NEW.ordinal.toByte(),
            imageLink = "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images"
        )
        return MatchPlace(
            id = 1,
            name = "Restaurant",
            address = "Address",
            imageLink ="https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images",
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
        val places = remember { mutableStateListOf(placeholderPlace()) }
        //val isRefreshing reme

        AppTheme() {
            Surface(modifier = modifier) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp, vertical = 12.dp)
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
                                    text = "${places.size} result" + (if(places.size>1) "s" else ""),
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
            Row(
                modifier = Modifier.padding(bottom=8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (place.imageLink.isNotEmpty()) {
                    AsyncImage(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        model = place.imageLink,
                        contentDescription = null,
                        contentScale = ContentScale.Crop

                    )
                }
                Column(modifier=Modifier.padding(start=8.dp)) {
                    Text(
                        text = place.name,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            modifier = Modifier.size(16.dp),
                            imageVector = ic_moped_package,
                            contentDescription = null
                        )
                        Text(
                            modifier = Modifier.padding(start=4.dp, end=8.dp),
                            text = formatDec(place.estCost) + " " + place.currency,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Icon(
                            modifier = Modifier.size(16.dp),
                            imageVector = ic_schedule,
                            contentDescription = null
                        )
                        Text(
                            modifier = Modifier.padding(start=4.dp, end=8.dp),
                            text = place.estTimeMin.toString() + "-" + place.estTimeMax.toString() + " min",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Icon(
                            modifier = Modifier.size(16.dp),
                            imageVector = ic_star_fill,
                            contentDescription = null
                        )
                        Text(
                            text = formatDec(place.estStars, 1) + " (${place.estRates})",
                            style = MaterialTheme.typography.bodyMedium
                        )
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
        Column(
            modifier = Modifier
                .padding(bottom=24.dp, end=12.dp)
                .width(136.dp)
        ) {
            if (item.imageLink.isNotEmpty()) {
                Box() {
                    AsyncImage(
                        modifier = Modifier
                            .size(136.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        model = item.imageLink,
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier.padding(start=4.dp, top=4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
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
                modifier = Modifier.padding(top=4.dp),
                text = item.name,
                style = MaterialTheme.typography.labelLarge,
                softWrap = true,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            if(item.discount != 0.toByte()) {
                Row() {
                    val multiBy: Int = 100-item.discount
                    Text(
                        modifier = Modifier.padding(end=4.dp),
                        text = formatDec(ceilDiv(item.price * multiBy, 100)) + " " + currency,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                    Text(
                        text = formatDec(item.price) + currency,
                        style = MaterialTheme.typography.labelMedium.copy(
                            textDecoration = TextDecoration.LineThrough
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                }
            } else {
                Text(
                    text = formatDec(item.price) + currency,
                    style = MaterialTheme.typography.labelMedium
                )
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
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }



}


