package com.example.donutapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.AnyRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.donutapp.presentation.BottomNavBarScreens
import com.example.donutapp.presentation.DetailsScreen
import com.example.donutapp.presentation.DetailsViewModel
import com.example.donutapp.presentation.LoginScreen
import com.example.donutapp.presentation.MainScreen
import com.example.donutapp.ui.theme.DonutAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DonutAppTheme {
                DonutAppContent()
            }
        }
    }
}

@Composable
fun DonutAppContent() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login"){
        composable(route= "login"){
            LoginScreen(){
                navController.navigate("main")
            }
        }
        composable(route = "main"){
            MainScreen(onClick = {
                navController.navigate("details/${it}")
            }, onCartClick = { navController.navigate("cart") }
            )
        }
        composable(route= "details/{id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.StringType
                }
            )){
            val vm: DetailsViewModel = hiltViewModel()
            val state by vm.category.collectAsState()
            DetailsScreen(state){
                navController.popBackStack()
            }
        }
        composable("cart") {
            BottomNavBarScreens("Cart")
        }

    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DonutAppTheme {
       // DonutAppContent()
    }
}