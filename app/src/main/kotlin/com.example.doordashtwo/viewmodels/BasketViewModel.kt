package com.example.doordashtwo.viewmodels

import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue.Expanded
import androidx.compose.material3.SheetValue.Hidden
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import coil.compose.AsyncImage
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.applyDiscount
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.common.runOrLoad
import com.example.doordashtwo.data.BasketItem
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import com.example.doordashtwo.data.SearchPlace
import com.example.doordashtwo.ui.components.CheckColumn
import com.example.doordashtwo.ui.components.TagItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.serialization.json.JsonArrayBuilder
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.net.URL
import java.util.concurrent.Executors

class BasketViewModel(
    val items: SnapshotStateList<BasketItem> = mutableStateListOf(),
    val onBackClick: () -> Unit = {},
    val onProceedSuccess: () -> Unit = {}
): ViewModel() {
    val sum: MutableState<Int> = mutableIntStateOf(0)
    // TODO
    val currency_id: MutableState<Int> = mutableIntStateOf(1)
    val currency: MutableState<String> = mutableStateOf("Eur")
    private val executor = Executors.newSingleThreadExecutor()

    // TODO
    fun clear() {
        items.clear()
        sum.value = 0
    }

    fun removeItem(at: Int) {
        sum.value -= applyDiscount(items[at].price, items[at].discount)
        items.removeAt(at)
        if(items.isEmpty()) onBackClick()
    }

    fun addItems(list: List<BasketItem>) {
        items.addAll(list)
        for(item: BasketItem in list) {
            sum.value += applyDiscount(item.price, item.discount)
        }
    }

    fun proceed() {
        val json: String = buildJsonObject {
            put("client_id", 1)
            put("deliverer_id", 1)
            put("currency_id", 1)
            putJsonArray("items") {
                for(item: BasketItem in items) {
                    add(
                        buildJsonObject {
                            put("name", item.name)
                            put("price", formatDec(applyDiscount(item.price, item.discount)))
                            put("discount", item.discount)
                            put("amount", item.amount)
                            put("note", item.note)
                        }
                    )
                }
            }
        }.toString()
        executor.execute {
            DbDriver.postOrder(json)
        }
        clear()
        onProceedSuccess()
    }
}

