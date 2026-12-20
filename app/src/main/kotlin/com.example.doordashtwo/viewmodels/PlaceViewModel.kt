package com.example.doordashtwo.viewmodels


import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.data.Category
import com.example.doordashtwo.data.Place
import com.example.doordashtwo.data.SearchItem
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.util.concurrent.Executors

class PlaceViewModel(
    val placeId: Int = 1,
    val onItemClick: (Int) -> Unit = {},
    val onBackClick: () -> Unit = {},
    val place: MutableState<Place?> = mutableStateOf(null)
): ViewModel() {
    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())

    init {
        getInfo(placeId)
    }

    fun getItemsForCategory(category: Category): List<SearchItem> {
        if(place.value == null) return listOf()
        val list: MutableList<SearchItem> = mutableStateListOf()
        for(itemId: Int in category.items) {
            place.value!!.itemsMapped[itemId]?.let { list.add(it) }
        }
        return list
    }

    fun getInfo(placeId: Int) {
        executor.execute {
            val json: String
            if (DbDriver.isValid()) {
                json = DbDriver.fetchPlace(placeId)
            } else {
                //if(isNetworkAvailable(context)) DbPostgres.connect()
                val url: URL = javaClass.getResource("/example_place.json") ?: URL("")
                json = url.readText()
            }

            handler.post {
                val placeStr = JSONObject(json)

                val itemsArr = placeStr.getJSONArray("items")
                val itemsMapped: MutableMap<Int, SearchItem> = mutableMapOf()
                for (x in 0..<itemsArr.length()) {
                    val itemStr: JSONObject = itemsArr.getJSONObject(x)
                    val itemId: Int = itemStr.getInt("id")
                    itemsMapped[itemId] = SearchItem(
                        id = itemId,
                        name = itemStr.getString("name"),
                        price = itemStr.getInt("price"),
                        discount = itemStr.optInt("discount", 0).toByte(),
                        tagId = itemStr.getInt("tag_id").toByte(),
                        imageLink = itemStr.getString("image")
                    )
                }

                val catsArr = placeStr.getJSONArray("categories")
                val cats: MutableList<Category> = mutableListOf()
                for (x in 0..<catsArr.length()) {
                    val catsStr: JSONObject = catsArr.getJSONObject(x)
                    val itemIdArr: JSONArray = catsStr.optJSONArray("item_id") ?: continue
                    val itemIds: MutableList<Int> = mutableListOf()
                    (0 until itemIdArr.length()).forEach { y ->
                        itemIds.add(itemIdArr.getInt(y))
                    }

                    cats.add(
                        Category(
                            name = catsStr.getString("name"),
                            items = itemIds
                        )
                    )
                }

                val servicesArr = placeStr.getJSONArray("services")
                val services: MutableList<Int> = mutableListOf()
                for (x in 0..<servicesArr.length()) {
                    services.add(servicesArr.getInt(x))
                }

                place.value = Place(
                    id = placeId,
                    name = placeStr.getString("name"),
                    legalName = placeStr.getString("legal_name"),
                    businessRegName = placeStr.getString("business_reg_name"),
                    address = placeStr.getString("address"),
                    billingAddress = placeStr.getString("billing_address"),
                    email = placeStr.getString("email"),
                    website = placeStr.getString("website"),
                    phone = placeStr.getString("phone"),
                    regCode = placeStr.getString("reg_code"),
                    timeOpen = placeStr.getInt("time_open"),
                    timeClosed = placeStr.getInt("time_closed"),
                    imageLogoLink = placeStr.getString("image_logo"),
                    imageBannerLink = placeStr.getString("image_banner"),
                    currency = placeStr.getString("currency"),
                    services = services,
                    itemsMapped = itemsMapped,
                    categories = cats
                )
            }
        }
    }
}
