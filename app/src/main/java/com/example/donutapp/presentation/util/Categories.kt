package com.example.donutapp.presentation.util

import androidx.annotation.DrawableRes

data class Categories(
    @DrawableRes val img: Int,
    val name: String,
    val price: Double = 4.0
)