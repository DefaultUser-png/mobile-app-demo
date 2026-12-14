package com.example.doordashtwo.navmenu

import android.util.Log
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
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
import org.json.JSONArray
import org.json.JSONObject
import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import java.math.RoundingMode
import java.net.URL
import kotlin.Int
import kotlin.String

class OptPlace {
    data class Item (
        val id: Int,
        val name: String,
        val price: BigDecimal,
        val discount: Byte,
        val tagId: Byte,
        val imageLink: String,
        val imageBitmap: ImageBitmap?
    )

    data class Category (
        val name: String,
        val items: List<Int>
    )

    data class Place (
        val id: Int,
        val name: String,
        val legalName: String,
        val businessRegName: String,
        val address: String,
        val billingAddress: String,
        val email: String,
        val website: String,
        val phone: String,
        val regCode: BigInteger,
        val timeOpen: BigDecimal,
        val timeClosed: BigDecimal,
        val imageLink: String,
        val imageBitmap: ImageBitmap?,
        val currency: String,
        val services: List<Int>,
        val items: List<PageSearch.MatchItem>,
        val categories: List<PageSearch.MatchItem>,
        val estCost: BigDecimal,
        val estTimeMin: Int,
        val estTimeMax: Int,
        val estStars: BigDecimal,
        val estRates: Int,
    )

/*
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
*/

}


