package com.example.donutapp.data

import androidx.annotation.DrawableRes

data class Featured(
    @DrawableRes val img: Int,
    val name: String,
    val price: Double
)