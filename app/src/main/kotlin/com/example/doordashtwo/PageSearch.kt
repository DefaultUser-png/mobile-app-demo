package com.example.doordashtwo

import android.app.Application
import android.graphics.BitmapFactory
import android.graphics.drawable.BitmapDrawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doordashtwo.ui.icons.ic_close
import com.example.doordashtwo.ui.icons.ic_moped_package
import com.example.doordashtwo.ui.icons.ic_schedule
import com.example.doordashtwo.ui.icons.ic_search
import com.example.doordashtwo.ui.icons.ic_star_fill

enum class bFoodLabel {
    NONE,
    POPULAR,
    NEW,
    LIMITED
}

data class MatchPlace (
    val title: String,
    val logo: ImageBitmap?,
    val expectedCost: Int,
    val currency: String,
    val expectedTimeMin: Int,
    val expectedTimeMax: Int,
    val ratingStars: Int,
    val ratingCount: Int
)

data class MatchFood (
    val title: String,
    val image: ImageBitmap?,
    val cost: Int,
    val costDiscount: Byte,
    val label: FoodLabel
)

enum class FoodLabel (
    val id: Byte,
    val title: String,
    val color: Color
)

fun placeholderBlockPlace(): MatchPlace {
    return MatchPlace(
        title = "Restaurant",
        logo = null,
        expectedCost = 399,
        currency = "Eur",
        expectedTimeMin = 30,
        expectedTimeMax = 55,
        ratingStars = 48,
        ratingCount = 8605
    )
}

fun placeholderBlockFood(): MatchFood {
    return MatchFood(
        title = "Food",
        image = null,
        cost = 2055,
        costDiscount = 25,
        label = FoodLabel.va()
    )
}

@Preview(showBackground = true)
@Composable
fun PageSearch(modifier: Modifier = Modifier) {
    TextField(
        state = rememberTextFieldState(),
        leadingIcon = {
            Icon(
                imageVector = ic_search,
                contentDescription = null
            )
        },
        placeholder = { Text("Search") },
        trailingIcon = {
            IconButton(onClick = {}) {
                Icon(imageVector = ic_close, contentDescription = null);
            }
        }
    )
}




@Preview(showBackground = true)
@Composable
fun BlockPlace(match: MatchPlace = placeholderBlockPlace()) {
    Column() {
        Row() {
            if (match.logo == null) {
                Image(
                    //bitmap = match.logo,
                    painter =  painterResource(R.drawable.logo_hesburger),
                    contentDescription = null,
                    modifier = Modifier.size(72.dp)
                )
            }
            Column() {
                Text(match.title)
                Row() {
                    Icon(imageVector = ic_moped_package, contentDescription = null)
                    Text(match.expectedCost.toString() + match.currency)
                    Icon(imageVector = ic_schedule, contentDescription = null)
                    Text(match.expectedTimeMin.toString() + "-" + match.expectedTimeMax.toString() + "min")
                    Icon(imageVector = ic_star_fill, contentDescription = null)
                    Text(match.ratingStars.toString() + "(" + match.ratingCount.toString() + ")")
                }
            }
        }
        LazyRow() {
            items(5) { index ->
                BlockFood()
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
fun BlockFood(match: MatchFood = placeholderBlockFood(), currency: String = "Eur") {
    Column () {
        if (match.image == null) {
            Box() {
                Image(
                    //bitmap = match.image,
                    painter = painterResource(R.drawable.logo_hesburger),
                    contentDescription = null,
                    modifier = Modifier.size(72.dp)
                )
                Column() {
                    when(match.label) {
                        FoodLabel.NONE -> TODO()
                        FoodLabel.POPULAR -> Text("Popular")
                        FoodLabel.NEW -> Text("New")
                        FoodLabel.LIMITED -> Text("Limited")
                    }
                    if(match.costDiscount != 0.toByte()) {
                        Text("-" + match.costDiscount.toString() + "%")
                    }
                }
            }
        }
        if(match.costDiscount != 0.toByte()) {
            Text(
                text = match.cost.toString() + currency,
                style = TextStyle(textDecoration = TextDecoration.LineThrough)
            )
            Text((match.cost * (100-match.costDiscount) / 100).toString() + currency)
        } else {
            Text(match.cost.toString() + currency)
        }

    }
}
