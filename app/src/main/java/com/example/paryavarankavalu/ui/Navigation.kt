package com.example.paryavarankavalu.ui

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Home : Screen("home")
    object Profile : Screen("profile")
    object PlantATree : Screen("plant_a_tree")
    object Report : Screen("report")
}
