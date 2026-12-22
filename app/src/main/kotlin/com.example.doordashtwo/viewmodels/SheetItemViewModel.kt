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
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.common.runOrLoad
import com.example.doordashtwo.data.BasketItem
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import com.example.doordashtwo.ui.components.CheckColumn
import com.example.doordashtwo.ui.components.TagItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.net.URL
import java.util.concurrent.Executors
import kotlin.collections.forEach

class SheetItemViewModel(
    val isVisible: MutableState<Boolean> = mutableStateOf(false),
    val itemState: MutableState<Item?> = mutableStateOf(null),
    val onAdd: (List<BasketItem>) -> Unit = {}
): ViewModel() {
    val amountState: MutableState<Int> = mutableIntStateOf(1)
    val curItemPriceState: MutableState<Int> = mutableIntStateOf(1)
    val totalPriceState: MutableState<Int> = mutableIntStateOf(1)
    val proceedState: MutableState<Boolean> = mutableStateOf(false)
    val bonusesSelected: SnapshotStateList<SnapshotStateList<Int>> = mutableStateListOf()
    val traitsSelected: SnapshotStateList<SnapshotStateList<Int>> = mutableStateListOf()

    @OptIn(ExperimentalMaterial3Api::class)
    val sheetState: SheetState = SheetState(
        // Partially expanded is bugged
        enabledValues = setOf(Hidden, Expanded),
        positionalThreshold = { 56f },
        velocityThreshold = { 125f }
    )

    fun showSheet(itemId: Int) {
        getItemInfo(itemId)
        isVisible.value = true
    }

    @OptIn(ExperimentalMaterial3Api::class)
    fun hideSheet(scope: CoroutineScope) {
        itemState.value = null
        scope.launch { sheetState.hide() }.invokeOnCompletion {
            if (!sheetState.isVisible) isVisible.value = false
        }
    }

    // I just wanna finish the demo at this point
    fun calcItemPrice() {
        curItemPriceState.value = itemState.value!!.price
        for(menuId: Int in traitsSelected.indices) {
            for(traitId: Int in traitsSelected[menuId]) {
                curItemPriceState.value += itemState.value!!.traits[menuId].itmsPrice[traitId]
            }
        }
        curItemPriceState.value *= amountState.value

        totalPriceState.value = curItemPriceState.value
        for(menuId: Int in bonusesSelected.indices) {
            for(bonusId: Int in bonusesSelected[menuId]) {
                totalPriceState.value += itemState.value!!.bonuses[menuId].itmsPrice[bonusId]
            }
        }
    }

    fun canProceed(): Boolean {
        for(menuId: Int in traitsSelected.indices) {
            val opt: Options = itemState.value!!.traits[menuId]
            if(opt.required && traitsSelected[menuId].isEmpty()) return false
        }
        for(menuId: Int in bonusesSelected.indices) {
            val opt: OptionsBonus = itemState.value!!.bonuses[menuId]
            if(opt.required && bonusesSelected[menuId].isEmpty()) return false
        }
        return true
    }


    fun getAsBasketList(): List<BasketItem> {
        if(itemState.value == null) return listOf()

        var note: String = ""
        for(menuId: Int in traitsSelected.indices) {
            for(traitId: Int in traitsSelected[menuId]) {
                val option: Options = itemState.value!!.traits[menuId]
                val traitName: String = option.itmsName[traitId]
                val traitPrice: String = formatDec(option.itmsPrice[traitId])
                note += "$traitName - $traitPrice ${itemState.value!!.currency}\n"
            }
        }

        val list: MutableList<BasketItem> = mutableListOf()
        list.add(
            BasketItem(
                id = itemState.value!!.id,
                name = itemState.value!!.name,
                price = curItemPriceState.value,
                discount = itemState.value!!.discount,
                amount = amountState.value,
                note = note.dropLast(1)
            )
        )

        for(menuId: Int in bonusesSelected.indices) {
            for(bonusId: Int in bonusesSelected[menuId]) {
                val option: OptionsBonus = itemState.value!!.bonuses[menuId]
                list.add(
                    BasketItem(
                        id = option.itmsId[bonusId],
                        name = option.itmsName[bonusId],
                        price = option.itmsPrice[bonusId],
                        discount = option.discount,
                        amount = amountState.value,
                        note = ""
                    )
                )
            }
        }

        return list
    }

    fun getItemInfo(itemId: Int) {
        val executor = Executors.newSingleThreadExecutor()
        val handler = Handler(Looper.getMainLooper())

        executor.execute {
            val json: String = runOrLoad(
                { DbDriver.fetchItem(itemId) },
                "example_item"
            ) ?: return@execute

            handler.post {
                amountState.value = 1
                bonusesSelected.clear()
                traitsSelected.clear()

                val item = JSONObject(json)

                val bonuses: MutableList<OptionsBonus> = mutableListOf()
                val bonusArr = item.optJSONArray("bonuses")
                if (bonusArr != null) {
                    (0 until bonusArr.length()).forEach { x ->
                        val bonusStr: JSONObject = bonusArr.getJSONObject(x)

                        val itmId: MutableList<Int> = mutableListOf()
                        val itmName: MutableList<String> = mutableListOf()
                        val itPrice: MutableList<Int> = mutableListOf()
                        val bonusItmArr = bonusStr.getJSONArray("items")
                        (0 until bonusItmArr.length()).forEach { y ->
                            val str: JSONObject = bonusItmArr.getJSONObject(y)
                            itmId.add(str.getInt("id"))
                            itmName.add(str.getString("name"))
                            itPrice.add(str.getInt("price"))
                        }

                        bonuses.add(
                            OptionsBonus(
                                desc = bonusStr.getString("desc"),
                                discount = bonusStr.optInt("discount", 0).toByte(),
                                required = bonusStr.getBoolean("required"),
                                multiple = bonusStr.getBoolean("multiple"),
                                itmsName = itmName,
                                itmsPrice = itPrice,
                                itmsId = itmId
                            )
                        )
                        bonusesSelected.add(mutableStateListOf())
                    }
                }


                val traits: MutableList<Options> = mutableListOf()
                val traitArr = item.optJSONArray("traits")
                if (traitArr != null) {
                    (0 until traitArr.length()).forEach { x ->
                        val traitStr: JSONObject = traitArr.getJSONObject(x)

                        val itmName: MutableList<String> = mutableListOf()
                        val itPrice: MutableList<Int> = mutableListOf()
                        val traitItmArr = traitStr.getJSONArray("options")
                        (0 until traitItmArr.length()).forEach { y ->
                            val str: JSONObject = traitItmArr.getJSONObject(y)
                            itmName.add(str.getString("name"))
                            itPrice.add(str.getInt("price"))
                        }

                        traits.add(
                            Options(
                                desc = traitStr.getString("desc"),
                                discount = traitStr.optInt("discount", 0).toByte(),
                                required = traitStr.getBoolean("required"),
                                multiple = traitStr.getBoolean("multiple"),
                                itmsName = itmName,
                                itmsPrice = itPrice,
                            )
                        )
                        traitsSelected.add(mutableStateListOf())
                    }
                }

                itemState.value = Item(
                    name = item.getString("name"),
                    desc = item.getString("desc"),
                    disclaimer = item.getString("disclaimer"),
                    price = item.getInt("price"),
                    discount = item.optInt("discount", 0).toByte(),
                    tagId = item.optInt("tag_id", 0).toByte(),
                    imageLink = item.getString("image"),
                    bonuses = bonuses,
                    traits = traits
                )
                curItemPriceState.value = itemState.value!!.price
                totalPriceState.value = itemState.value!!.price
                proceedState.value = canProceed()
            }
        }
    }
}

