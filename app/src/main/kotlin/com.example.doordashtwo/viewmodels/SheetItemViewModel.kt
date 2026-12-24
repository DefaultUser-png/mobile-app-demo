package com.example.doordashtwo.viewmodels

import android.os.Handler
import android.os.Looper
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue.Expanded
import androidx.compose.material3.SheetValue.Hidden
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.applyDiscount
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.common.runOrLoad
import com.example.doordashtwo.data.BasketItem
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.concurrent.Executors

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
        val item: Item = itemState.value!!
        curItemPriceState.value = item.price
        for(menuId: Int in traitsSelected.indices) {
            val menu: Options = item.traits[menuId]
            for(traitId: Int in traitsSelected[menuId]) {
                curItemPriceState.value += applyDiscount(menu.itmsPrice[traitId], menu.discount)
            }
        }
        curItemPriceState.value *= amountState.value

        totalPriceState.value = applyDiscount(curItemPriceState.value, item.discount)
        for(menuId: Int in bonusesSelected.indices) {
            val menu: OptionsBonus = item.bonuses[menuId]
            for(bonusId: Int in bonusesSelected[menuId]) {
                totalPriceState.value += applyDiscount(menu.itmsPrice[bonusId], menu.discount)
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
                { DbDriver.getItem(itemId) },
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
                    currency = item.getString("currency"),
                    price = item.getInt("price"),
                    discount = item.optInt("discount", 0).toByte(),
                    tagId = item.optInt("tag_id", 0).toByte(),
                    imageLink = item.getString("image"),
                    bonuses = bonuses,
                    traits = traits
                )
                val price: Int = applyDiscount(
                    itemState.value!!.price,
                    itemState.value!!.discount
                )
                curItemPriceState.value = price
                totalPriceState.value = price
                proceedState.value = canProceed()
            }
        }
    }
}

