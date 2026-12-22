package com.example.coforgeretailbankingapplication.presentation.navigation

sealed class BottomNavigationItem(
    val route: String,
    val title: String,
    val icon: String
) {

    data object Home :
        BottomNavigationItem("home", "Home", "⌂")

    data object Payments :
        BottomNavigationItem("payments", "Payments", "⇄")

    data object Cards :
        BottomNavigationItem("cards", "Cards", "▣")

    data object Profile :
        BottomNavigationItem("profile", "Profile", "●")
}