package com.example.donutapp.presentation.details

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.donutapp.R
import com.example.donutapp.presentation.util.Categories
import com.example.donutapp.ui.theme.Background
import com.example.donutapp.ui.theme.Primary
import com.example.donutapp.ui.theme.TextColor


@Composable
fun DetailsScreen(state: Categories? = null, navigateBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Background)
    ) {
        BackButton(navigateBack)
        Img(state)
        DetailsContainer(state)
    }
}

@Composable
fun BackButton(navigateBack: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(top = 42.dp, start = 24.dp)
            .size(32.dp)
            .clickable { navigateBack() },
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_back_arrow), contentDescription = "back",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 6.dp)
        )
    }
}

@Composable
fun Img(state: Categories? = null) {
    Image(
        painter = painterResource(id = state?.img ?: R.drawable.pumpkin_spice),
        contentDescription = state?.name,
        modifier = Modifier
            .fillMaxWidth()
            .height(294.dp)
    )
}

@Composable
fun DetailsContainer(state: Categories? = null) {
    var isVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current
    Box(modifier = Modifier.padding(top = 24.dp)) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxHeight()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp)) {
                    Text(
                        state?.name ?: "Pumpkin Spice",
                        color = TextColor,
                        modifier = Modifier.weight(0.5f),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Image(
                        painter = painterResource(id = R.drawable.ic_favorite),
                        contentDescription = "favorite",
                        modifier = Modifier
                            .size(39.dp)
                            .clickable {
                                Toast.makeText(
                                    context,
                                    "Added to favorite Successfully",
                                    Toast.LENGTH_SHORT
                                ).show()
                            })
                }
                Text(
                    "Glazed old fashioned pumpkin spice cake donut . 410 cal", color = TextColor,
                    modifier = Modifier
                        .width(250.dp)
                        .padding(vertical = 12.dp)
                        .padding(start = 16.dp),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
                Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    Text(
                        "Allergen & ingredients", color = TextColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Image(
                        painter = painterResource(id = if (isVisible) R.drawable.ic_up_arrow2 else R.drawable.ic_down_arrow2),
                        contentDescription = "down arrow",
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .padding(top = 2.dp)
                            .width(12.dp)
                            .height(10.dp)
                            .clickable { isVisible = !isVisible })
                }
                if (isVisible) {
                    Text(
                        "May contain Milk, Eggs, Wheat, Tree Nuts, Peanuts, Seasame and Soy.",
                        color = TextColor,
                        modifier = Modifier
                            .width(250.dp)
                            .padding(top = 8.dp, start = 16.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Normal,
                        lineHeight = 16.sp
                    )
                    Text(
                        "For additional nutritional information, please visit", color = TextColor,
                        modifier = Modifier
                            .width(273.dp)
                            .padding(top = 8.dp, start = 16.dp),
                        fontSize = 8.sp, lineHeight = 8.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        "glazeddonuts.com/nutrition.", color = TextColor,
                        modifier = Modifier
                            .width(273.dp)
                            .padding(start = 16.dp),
                        fontSize = 8.sp, lineHeight = 8.sp,
                        fontWeight = FontWeight.Normal,
                        style = TextStyle(textDecoration = TextDecoration.Underline)
                    )
                }
                CardUI(context, state)
            }
        }
    }
}

@Composable
fun CardUI(context: Context, state: Categories?) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Background
        ), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 12.dp)
    ) {
        Row(modifier = Modifier.padding(20.dp)) {
            Column(modifier = Modifier.weight(0.5f)) {
                Text(
                    "Price", color = TextColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    "$ ${state?.price}", color = TextColor,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                var state by remember { mutableIntStateOf(1) }

                IconsUI(R.drawable.ic_minus, "minus") {
                    state--
                }
                Text(
                    "$state", color = TextColor, fontSize = 15.sp,
                    fontWeight = FontWeight.Medium, modifier = Modifier.padding(horizontal = 12.dp)
                )
                IconsUI(R.drawable.ic_plus, "plus") {
                    state++
                }
            }
        }
        Button(
            onClick = {
                Toast.makeText(context, "Added to bag Successfully", Toast.LENGTH_SHORT).show()
            },
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Primary),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 8.dp)
        ) {
            Text(
                "Add to bag", color = Color.White, fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun IconsUI(icon: Int, iconDescription: String, onIconClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(26.dp)
            .clip(CircleShape)
            .background(color = Color.White)
            .clickable { onIconClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = iconDescription,
            modifier = Modifier
                .width(8.dp)
                .height(24.dp)
        )
    }
}