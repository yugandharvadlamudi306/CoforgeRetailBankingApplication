package com.example.coforgeretailbankingapplication.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.coforgeretailbankingapplication.presentation.navigation.BottomNavigationItem

@Composable
fun MainScreen() {

    val navController = rememberNavController()

    val items = listOf(
        BottomNavigationItem.Home,
        BottomNavigationItem.Payments,
        BottomNavigationItem.Cards,
        BottomNavigationItem.Profile
    )

    val navBackStackEntry by
        navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {

            NavigationBar {

                items.forEach { item ->

                    NavigationBarItem(

                        selected = currentRoute == item.route,

                        onClick = {

                            navController.navigate(item.route) {

                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true

                                restoreState = true
                            }
                        },

                        icon = {
                            Text(item.icon)
                        },

                        label = {
                            Text(item.title)
                        }
                    )
                }
            }
        }

    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = BottomNavigationItem.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {

            composable(BottomNavigationItem.Home.route) {
                HomeScreen()
            }

            composable(BottomNavigationItem.Payments.route) {
                PaymentsScreen()
            }

            composable(BottomNavigationItem.Cards.route) {
                CardsScreen()
            }

            composable(BottomNavigationItem.Profile.route) {
                ProfileScreen()
            }
        }
    }
}