package com.example.coforgeretailbankingapplication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.coforgeretailbankingapplication.presentation.HomeScreen
import com.example.coforgeretailbankingapplication.presentation.LoginScreen
import com.example.coforgeretailbankingapplication.presentation.MainScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(
                onLoginSuccess = { customerName ->

                    navController.navigate(
                        "main"
                    ) {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable("main"){
            MainScreen()
        }

    }
}