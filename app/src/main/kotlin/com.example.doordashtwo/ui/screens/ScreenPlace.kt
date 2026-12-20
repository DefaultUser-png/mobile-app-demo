package com.example.doordashtwo.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.doordashtwo.common.formatDec
import com.example.doordashtwo.data.Category
import com.example.doordashtwo.data.Place
import com.example.doordashtwo.data.SearchItem
import com.example.doordashtwo.ui.components.SearchItem
import com.example.doordashtwo.ui.icons.ic_favorite
import com.example.doordashtwo.ui.icons.ic_moped_package
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_star_fill
import com.example.doordashtwo.viewmodels.PlaceViewModel
import com.example.test.ic_arrow_back
import com.example.test.ic_share


@Preview(showBackground = true)
@Composable
fun ScreenPlace(place: Place = Place()) {
    Surface(modifier = Modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 12.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = ic_arrow_back,
                            contentDescription = null
                        )
                    }
                    Text(
                        modifier = Modifier.padding(start = 8.dp),
                        text = place.name,
                        style = MaterialTheme.typography.bodyLarge,
                        softWrap = true,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(modifier = Modifier.align(Alignment.CenterEnd)) {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = ic_favorite,
                            contentDescription = null
                        )
                    }
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = ic_share,
                            contentDescription = null
                        )
                    }
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = ic_search,
                            contentDescription = null
                        )
                    }
                }
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                item {
                    if (place.imageBannerLink.isNotEmpty()) {
                        AsyncImage(
                            modifier = Modifier
                                .height(166.dp),
                            //.clip(RoundedCornerShape(8.dp)),
                            model = place.imageBannerLink,
                            contentDescription = null,
                            contentScale = ContentScale.FillWidth
                        )
                    }
                }

                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                MaterialTheme.colorScheme.surfaceDim,
                                RoundedCornerShape(8.dp)
                            )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (place.imageLogoLink.isNotEmpty()) {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(66.dp)
                                            .clip(RoundedCornerShape(8.dp)),
                                        model = place.imageLogoLink,
                                        contentDescription = null,
                                        contentScale = ContentScale.Crop
                                    )
                                }

                                Column() {
                                    Text(
                                        text = place.name,
                                        style = MaterialTheme.typography.titleLarge,
                                        softWrap = true,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "More info >",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            modifier = Modifier.size(16.dp),
                                            imageVector = ic_star_fill,
                                            contentDescription = null
                                        )
                                        Text(
                                            text = formatDec(place.estStars, 1),
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                    Text(
                                        text = "(${place.estRates})",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }

                                Row(
                                    modifier = Modifier.padding(horizontal = 48.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        modifier = Modifier.size(16.dp),
                                        imageVector = ic_moped_package,
                                        contentDescription = null
                                    )
                                    Text(
                                        modifier = Modifier.padding(start=4.dp),
                                        text = formatDec(place.estCost) + " " + place.currency,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }

                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            modifier = Modifier.size(16.dp),
                                            imageVector = ic_schedule,
                                            contentDescription = null
                                        )
                                        Text(
                                            modifier = Modifier.padding(start = 4.dp),
                                            text = place.estTimeMin.toString() + "-" + place.estTimeMax.toString(),
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                    Text(
                                        modifier = Modifier.padding(start = 4.dp, end = 8.dp),
                                        text = "min",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }

               items(place.categories.size) { index -> CompCategory(place.categories[index], place.itemsMapped, place.currency) }
            }
        }
    }
}

//@Preview(showBackground = true)
@Composable
private fun CompCategory(category: Category = Category(), itemsMapped: Map<Int, SearchItem>, currency: String) {
    val items: MutableList<SearchItem> = mutableListOf()
    for(itemId: Int in category.items) {
        itemsMapped[itemId]?.let { items.add(it) }
    }
    val vm: PlaceViewModel = viewModel()
    Column() {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = category.name,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                modifier = Modifier.align(Alignment.CenterEnd),
                text = "All >",
                style = MaterialTheme.typography.labelMedium
            )
        }
        LazyRow() {
            items(items.size) { index ->
                SearchItem(
                    items[index],
                    currency,
                    { vm.onItemClick(items[index].id) }
                )
            }
        }
    }
}

