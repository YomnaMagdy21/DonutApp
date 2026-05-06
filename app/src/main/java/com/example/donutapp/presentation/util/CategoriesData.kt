package com.example.donutapp.presentation.util

import com.example.donutapp.R

fun getFeaturedData(): List<Categories> = listOf(
    Categories(R.drawable.pumpkin_spice, "Pumpkin Spice", 4.00),
    Categories(R.drawable.strawberry_lemon, "Strawberry Lemon", 3.75)
)

fun getHotDrinksData(): List<Categories> = listOf(
    Categories(R.drawable.original_coffee, "Original Coffee"),
    Categories(R.drawable.tea, "Tea"),
    Categories(R.drawable.espresso, "Espresso")
)

fun getIcedDrinksData(): List<Categories> = listOf(
    Categories(R.drawable.iced_latte, "Iced Latte"),
    Categories(R.drawable.iced_macchiato, "Iced Macchiato"),
    Categories(R.drawable.iced_coffee_with_milk, "Iced Coffee with Milk")
)

fun getDonutsData(): List<Categories> = listOf(
    Categories(R.drawable.rasberry_vanilla, "Rasberry Vanilla"),
    Categories(R.drawable.tripple_chocolate, "Tripple Chocolate"),
    Categories(R.drawable.classic_sprinkles, "Classic Sprinkles")
)