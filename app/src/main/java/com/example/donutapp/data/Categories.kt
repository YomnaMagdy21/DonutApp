package com.example.donutapp.data

import androidx.annotation.DrawableRes

data class Categories(
    @DrawableRes val img: Int,
    val name: String,
    val price: Double = 4.0
)
