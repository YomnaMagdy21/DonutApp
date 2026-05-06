package com.example.donutapp.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.donutapp.R
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.donutapp.presentation.util.Categories
import com.example.donutapp.presentation.util.getDonutsData
import com.example.donutapp.presentation.util.getHotDrinksData
import com.example.donutapp.presentation.util.getIcedDrinksData
import com.example.donutapp.ui.theme.Background
import com.example.donutapp.ui.theme.Gray
import com.example.donutapp.ui.theme.Primary
import com.example.donutapp.ui.theme.TextColor


@Composable
fun HomeScreen(state: List<Categories>, onClick: (String) -> Unit, onCartClick: () -> Unit) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxSize()
            .background(color = Background)
            .padding(horizontal = 18.dp, vertical = 12.dp)
    ) {
        TopBarUI(onCartClick)
        Title()
        SubTitles("Featured")
        Featured(state, onClick)
        SubTitles("Categories")
        CategoriesButtons(onClick)
    }
}

@Composable
fun TopBarUI(onCartClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth()) {
        var isVisible by remember { mutableStateOf(false) }
        var location by remember { mutableStateOf("Choose a location") }
        Box(modifier = Modifier.width(180.dp)) {
            if (isVisible) {
                LocationsCard { address ->
                    location = address
                    isVisible = false
                }
            }
            Card(elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
                Row(
                    modifier = Modifier
                        .background(color = Color.White)
                        .padding(8.dp)
                        .width(170.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_location),
                        contentDescription = "location"
                    )
                    Text(
                        location, modifier = Modifier.padding(horizontal = 10.dp),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextColor
                    )
                    Image(
                        painter = painterResource(id = if (isVisible) R.drawable.ic_up_arrow2 else R.drawable.ic_down_arrow2),
                        contentDescription = "arrow",
                        modifier = Modifier
                            .size(10.dp)
                            .clickable { isVisible = !isVisible })
                }
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Card(
            modifier = Modifier.size(32.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.cart), contentDescription = "cart",
                modifier = Modifier
                    .padding(6.dp)
                    .clickable { onCartClick() })
        }
    }
}

@Composable
fun LocationsCard(onLocationClick: (String) -> Unit) {
    val locations: List<Pair<String, String>> = listOf(
        "1505 Broadway St." to "Detroit, MI 48226",
        "4530 Schoen Rd." to "Utica, MI 48315",
        "2835 Telegram Rd." to "Flat Rock, MI 48134"
    )
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .height(160.dp)
            .width(188.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
        )
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp)
        )
        LazyColumn {
            itemsIndexed(locations) { index, (address, city) ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .fillMaxWidth()
                        .clickable { onLocationClick(address) }) {
                    Text(
                        text = address,
                        color = TextColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        text = city, color = Gray, modifier = Modifier.padding(bottom = 4.dp),
                        fontSize = 8.sp, fontWeight = FontWeight.Medium, lineHeight = 8.sp
                    )
                    if (index != locations.lastIndex) {
                        HorizontalDivider(color = Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun Title() {
    Row(modifier = Modifier.padding(top = 24.dp)) {
        Text("NEW ", color = TextColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(
            "Pumpkin Spice donut!",
            color = TextColor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun SubTitles(subTitle: String) {
    Text(
        subTitle, color = TextColor, modifier = Modifier.padding(top = 24.dp),
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun Featured(data: List<Categories>, onClick: (String) -> Unit) {
    LazyRow {
        items(data) { item ->
            FeaturedItem(item, onClick)
        }
    }
}

@Composable
fun FeaturedItem(item: Categories, onClick: (String) -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
        ), modifier = Modifier
            .padding(end = 12.dp, start = 2.dp, top = 12.dp)
            .clickable { onClick(item.name) }) {
        Column(modifier = Modifier.padding(12.dp)) {
            Image(
                painter = painterResource(id = item.img), contentDescription = "donuts",
                modifier = Modifier.size(145.dp)
            )
            Text(
                item.name, color = TextColor,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 12.dp)
            )
            Text(
                "$${item.price}", color = TextColor,
                fontWeight = FontWeight.Medium,
                fontSize = 12.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
fun CategoriesButtons(onClick: (String) -> Unit) {
    var selectedCategory by remember { mutableStateOf("Hot") }
    val categories = listOf("Hot", "Iced", "Donuts")

    Row(modifier = Modifier.padding(top = 12.dp)) {
        categories.forEachIndexed { index, category ->

            val isSelected = selectedCategory == category

            Buttons(
                btnName = when (category) {
                    "Hot" -> "Hot Drinks"
                    "Iced" -> "Iced Drinks"
                    else -> "Donuts"
                },
                textColor = if (isSelected) Color.White else TextColor,
                modifier = Modifier
                    .weight(1f)
                    .background(
                        if (isSelected) Primary else Color.White,
                        RoundedCornerShape(50)
                    )
                    .clickable { selectedCategory = category }
            )
            Spacer(modifier = Modifier.weight(0.2f))
        }
    }

    val state = when (selectedCategory) {
        "Hot" -> getHotDrinksData()
        "Iced" -> getIcedDrinksData()
        else -> {
            getDonutsData()
        }
    }

    CategoriesUI(state, onClick)
}

@Composable
fun Buttons(btnName: String, textColor: Color, modifier: Modifier = Modifier) {
    Text(
        btnName, color = textColor, fontSize = 12.sp,
        modifier = modifier.padding(vertical = 8.dp),
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.SemiBold,
    )
}

@Composable
fun CategoriesUI(items: List<Categories>, onClick: (String) -> Unit) {
//    LazyColumn(modifier = Modifier.padding(top = 12.dp)) {
//        items(items){ item ->
//            CategoriesItem(item)
//        }
//    }
    Column(modifier = Modifier.padding(top = 12.dp)) {
        items.forEach {
            CategoriesItem(it, onClick)
        }
    }
}

@Composable
fun CategoriesItem(item: Categories, onClick: (String) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically, modifier = Modifier
            .padding(top = 8.dp)
            .clickable { onClick(item.name) }) {
        Image(
            painter = painterResource(id = item.img), contentDescription = "coffee",
            modifier = Modifier.size(50.dp)
        )
        Text(item.name, color = TextColor, modifier = Modifier.padding(start = 12.dp))
    }
}
