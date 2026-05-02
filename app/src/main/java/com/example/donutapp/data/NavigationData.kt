package com.example.donutapp.data

import com.example.donutapp.R
import com.example.donutapp.presentation.util.NavigationItem

fun getNavigationItems(): List<NavigationItem> = listOf(
    NavigationItem("Home", R.drawable.ic_home,"home"),
    NavigationItem("Orders", R.drawable.ic_orders,"orders"),
    NavigationItem("Rewards", R.drawable.ic_reward,"rewards"),
    NavigationItem("Account", R.drawable.ic_person,"account"),
)