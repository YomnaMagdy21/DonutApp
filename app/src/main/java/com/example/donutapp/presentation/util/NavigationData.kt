package com.example.donutapp.presentation.util

import com.example.donutapp.R

fun getNavigationItems(): List<NavigationItem> = listOf(
    NavigationItem("Home", R.drawable.ic_home,"home"),
    NavigationItem("Orders", R.drawable.ic_orders,"orders"),
    NavigationItem("Rewards", R.drawable.ic_reward,"rewards"),
    NavigationItem("Account", R.drawable.ic_person,"account"),
)