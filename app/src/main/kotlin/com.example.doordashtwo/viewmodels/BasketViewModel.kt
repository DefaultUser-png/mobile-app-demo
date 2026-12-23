package com.example.doordashtwo.viewmodels

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.applyDiscount
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.BasketItem
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import java.util.concurrent.Executors

class BasketViewModel(
    val items: SnapshotStateList<BasketItem> = mutableStateListOf(),
    val onBackClick: () -> Unit = {},
    val onProceedSuccess: () -> Unit = {}
): ViewModel() {
    val sum: MutableState<Int> = mutableIntStateOf(0)
    // TODO
    val currency_id: MutableState<Int> = mutableIntStateOf(1)
    val currency: MutableState<String> = mutableStateOf("€")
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

