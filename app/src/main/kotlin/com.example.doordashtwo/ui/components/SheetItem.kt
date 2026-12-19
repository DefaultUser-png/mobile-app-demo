package com.example.doordashtwo.ui.components

import android.annotation.SuppressLint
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
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.BottomSheetScaffoldState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.SheetValue.Expanded
import androidx.compose.material3.SheetValue.Hidden
import androidx.compose.material3.SheetValue.PartiallyExpanded
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.doordashtwo.common.DbDriver
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.FoodLabel
import com.example.doordashtwo.data.Item
import com.example.doordashtwo.data.Options
import com.example.doordashtwo.data.OptionsBonus
import com.example.doordashtwo.ui.icons.ic_search
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.lang.Math.ceilDiv
import java.net.URL
import java.util.concurrent.Executors
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.javaClass

private val showSheet = mutableStateOf(false)
private val itemState: MutableState<Item?> = mutableStateOf(null)
@OptIn(ExperimentalMaterial3Api::class)
private val sheetState: SheetState = SheetState(
    // Partially expanded is bugged
    enabledValues = setOf(Hidden, Expanded),
    positionalThreshold = { 56f },
    velocityThreshold = { 125f }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemSheet(item: MutableState<Item?> = itemState, show: MutableState<Boolean> = showSheet) {
    //val sheetState = rememberBottomSheetState(SheetValue.Hidden)
    val scope: CoroutineScope = rememberCoroutineScope()

    if (show.value) {
        ModalBottomSheet(
            onDismissRequest = { hideSheet(scope) },
            sheetState = sheetState,
            properties = ModalBottomSheetProperties()
        ) {
            if(item.value != null) {
                Box() {
                    ItemSheetSurface(item.value!!)
                    Button(onClick = { hideSheet(scope) }) {
                        Text("Hide bottom sheet")
                    }

                }
            }

        }
    }
}


fun showSheet(itemId: Int) {
    getItemInfo(itemId, itemState)
    showSheet.value = true
}

@OptIn(ExperimentalMaterial3Api::class)
fun hideSheet(scope: CoroutineScope) {
    itemState.value = null
    scope.launch { sheetState.hide() }.invokeOnCompletion {
        if (!sheetState.isVisible) showSheet.value = false
    }
}


fun getItemInfo(itemId: Int, itemState: MutableState<Item?>) {
    val executor = Executors.newSingleThreadExecutor()
    val handler = Handler(Looper.getMainLooper())

    executor.execute {
        val json: String
        if (DbDriver.isValid()) {
            json = DbDriver.fetchItem(itemId)
        } else {
            //if(isNetworkAvailable(context)) DbPostgres.connect()
            val url: URL = itemState.javaClass.getResource("/example_item.json") ?: URL("")
            json = url.readText()
        }

        handler.post {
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
        }
    }
}




@Preview(showBackground = true)
@Composable
internal fun ItemSheetSurface(item: Item = Item()) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            if (item.imageLink.isNotEmpty()) {
                AsyncImage(
                    modifier = Modifier
                        .height(166.dp),
                    //.clip(RoundedCornerShape(8.dp)),
                    model = item.imageLink,
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth
                )
            }
        }
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceDim, RoundedCornerShape(8.dp))
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    if (item.tagId > 0)
                        TagItem(
                            FoodLabel.entries[item.tagId.toInt()].text,
                            FoodLabel.entries[item.tagId.toInt()].color,
                            Color.DarkGray
                        )
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    if (item.discount > 0) {
                        val multiBy: Int = 100 - item.discount
                        Text(
                            modifier = Modifier.padding(end = 4.dp),
                            text = formatDec(ceilDiv(item.price * multiBy, 100)) + " " + item.currency,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = formatDec(item.price) + item.currency,
                            style = MaterialTheme.typography.labelMedium.copy(
                                textDecoration = TextDecoration.LineThrough
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        Text(
                            modifier = Modifier.padding(end = 4.dp),
                            text = formatDec(item.price) + " " + item.currency,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    if(item.desc.isNotEmpty() && item.desc != "null")
                        Text(
                            text = item.desc,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    if(item.disclaimer.isNotEmpty() && item.disclaimer != "null")
                        Text(
                            text = item.disclaimer,
                            style = MaterialTheme.typography.bodyLarge
                        )

                }
            }

        }
        items(item.bonuses.size) { i -> CheckColumn(item.bonuses[i], item.currency) }
        items(item.traits.size) { i -> CheckColumn(item.traits[i], item.currency) }
    }
}
