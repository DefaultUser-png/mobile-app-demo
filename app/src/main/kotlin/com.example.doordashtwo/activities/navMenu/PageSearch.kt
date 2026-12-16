package com.example.doordashtwo.activities.navMenu

import android.os.Handler
import android.os.Looper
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.SearchItem
import com.example.doordashtwo.data.SearchPlace
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.composables.SearchItem
import com.example.doordashtwo.ui.icons.ic_moped_package
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_star_fill
import com.example.doordashtwo.ui.icons.ic_tune
import com.example.doordashtwo.ui.theme.AppTheme
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.util.concurrent.Executors

class PageSearch: MenuPage(
    "Search",
    ic_search,
    ic_search,
    0
) {
    @Composable
    override fun PageContent(modifier: Modifier) { SearchScreen(modifier) }


    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())


    fun getResults(list: SnapshotStateList<SearchPlace>) {
        executor.execute {
            val json: String
            if (DbDriver.isValid()) {
                json = DbDriver.fetchSearch("Pepper")
            } else {
                //if(isNetworkAvailable(context)) DbPostgres.connect()
                val url: URL = javaClass.getResource("/example_search.json") ?: URL("")
                json = url.readText()
            }


            handler.post {
                list.clear()
                val placesArr = JSONArray(json)
                (0 until placesArr.length()).forEach { x ->
                    val placeStr: JSONObject = placesArr.getJSONObject(x)

                    // Figure out how to resize it
                    val items: MutableList<SearchItem> = mutableListOf()
                    val itemsArr = placeStr.getJSONArray("items")
                    (0 until itemsArr.length()).forEach { y ->
                        val itemStr: JSONObject = itemsArr.getJSONObject(y)
                        items.add(
                            SearchItem(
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
                        SearchPlace(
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



    fun placeholderPlace(): SearchPlace {
        val item = SearchItem(
            id = 1,
            name = "Food",
            price = 2075,
            discount = 30,
            tagId = FoodLabel.NEW.ordinal.toByte(),
            imageLink = "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fcache.dominos.com%2Folo%2F6_165_0%2Fassets%2Fbuild%2Fimages%2Fpromo%2Fdominos_social_logo.jpg&f=1&nofb=1&ipt=4451c90dda20d81702f3c4423b36a0da2b1d90f7f354f73e883d1884feafc7b6&ipo=images"
        )
        return SearchPlace(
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
    fun CompPlace(place: SearchPlace = placeholderPlace()) {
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
                    SearchItem(place.items[index], place.currency)
                }
            }
        }
    }
}


