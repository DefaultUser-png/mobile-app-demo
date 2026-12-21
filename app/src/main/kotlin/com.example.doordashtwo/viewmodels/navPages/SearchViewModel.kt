package com.example.doordashtwo.viewmodels.navPages

import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.insert
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.doordashtwo.NavToPlace
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.runOrLoad
import com.example.doordashtwo.data.ItemType
import com.example.doordashtwo.data.SearchItem
import com.example.doordashtwo.data.SearchPlace
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.screens.navMenu.PageSearch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.util.concurrent.Executors
import kotlin.reflect.KFunction
import kotlin.time.Duration.Companion.milliseconds

class SearchViewModel(
    label: String = "Search",
    icon: ImageVector = ic_search,
    iconSelected: ImageVector = ic_search,
    notifs: Byte = 0,
    val places: SnapshotStateList<SearchPlace> = mutableStateListOf(),
    val itemTypes: SnapshotStateList<ItemType> = mutableStateListOf(),
    val onItemClick: (Int) -> Unit = {},
    val onPlaceClick: (Int) -> Unit = {}
): NavPageViewModel(
    label,
    icon,
    iconSelected,
    notifs
) {

    val textState: TextFieldState = TextFieldState()

    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())

    private var searchJob: Job? = null

    fun debounceResults(keyword: String, scope: CoroutineScope) {
        searchJob?.cancel()
        searchJob = scope.launch {
            delay(500.milliseconds)
            getResults(keyword)
        }
    }

    fun getResults(keyword: String) {
        if (keyword.isEmpty()) {
            places.clear()
            return
        }
        executor.execute {
            val json: String = runOrLoad(
                { DbDriver.fetchSearch(keyword) },
                "example_search"
            ) ?: return@execute

            handler.post {
                places.clear()
                val placesArr = JSONArray(json)
                for (x in 0..<placesArr.length()) {
                    val placeStr: JSONObject = placesArr.getJSONObject(x)

                    // Figure out how to resize it
                    val items: MutableList<SearchItem> = mutableListOf()
                    val itemsArr = placeStr.getJSONArray("items")
                    for (y in 0..<itemsArr.length()) {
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

                    places.add(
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


    fun getItemTypes() {
        executor.execute {
            val json: String = runOrLoad(
                { DbDriver.fetchItemTypes() },
                ""
            ) ?: return@execute

            handler.post {
                itemTypes.clear()
                val typesArr = JSONArray(json)
                for (x in 0..<typesArr.length()) {
                    val typeStr: JSONObject = typesArr.getJSONObject(x)
                    itemTypes.add(
                        ItemType(
                            name = typeStr.getString("name"),
                            imageLink = typeStr.optString("image", "")
                        )
                    )
                }
            }
        }
    }

    fun onTypeClick(name: String) {
        textState.edit {
            insert(0, name)
        }
        getResults(name)
    }

    fun onRefresh() {
        if(textState.text.isEmpty()) {
            getItemTypes()
        } else {
            getResults(textState.text as String)
        }
    }
}
