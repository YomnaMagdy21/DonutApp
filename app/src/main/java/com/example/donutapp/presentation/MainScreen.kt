package com.example.donutapp.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.donutapp.data.getNavigationItems
import com.example.donutapp.ui.theme.Background
import com.example.donutapp.ui.theme.Gray
import com.example.donutapp.ui.theme.Primary

@Preview(showBackground = true)
@Composable
fun MainScreen() {
    val bottomNavController = rememberNavController()
    val navigationItems = getNavigationItems()

    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {

                val currentRoute =
                    bottomNavController.currentBackStackEntryAsState().value?.destination?.route

                navigationItems.forEach { item ->

                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick = {
                            bottomNavController.navigate(item.route) {
                                popUpTo(bottomNavController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Image(
                                painter = painterResource(item.icon),
                                contentDescription = item.title,
                                modifier = Modifier.size(24.dp),
                                colorFilter = if (currentRoute == item.route)
                                    ColorFilter.tint(Primary) else ColorFilter.tint(Gray)
                            )
                        },
                        label = {
                            Text(
                                item.title,
                                color = if (currentRoute == item.route)
                                    Primary else Gray
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.White,
                    ))
                }
            }
        }
    ) { padding ->
        val vm: HomeViewModel = hiltViewModel()
        val state by vm.featured.collectAsState()
        NavHost(
            navController = bottomNavController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") { HomeScreen(state) }
            composable("orders") { BottomNavBarScreens("Orders") }
            composable("rewards") { BottomNavBarScreens("Rewards") }
            composable("account") { BottomNavBarScreens("Account") }
        }
    }
}