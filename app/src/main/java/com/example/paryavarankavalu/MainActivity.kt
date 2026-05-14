package com.example.paryavarankavalu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.paryavarankavalu.ui.*
import com.example.paryavarankavalu.ui.theme.ParyavaranKavaluTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ParyavaranKavaluTheme {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.Onboarding) }

                when (currentScreen) {
                    is Screen.Onboarding -> OnboardingScreen(
                        onDone = { currentScreen = Screen.Login }
                    )
                    is Screen.Login -> LoginScreen(
                        onLogin = { currentScreen = Screen.Home }
                    )
                    is Screen.Home -> HomeScreen(
                        onNavigate = { currentScreen = it }
                    )
                    is Screen.Profile -> ProfileScreen(
                        onNavigate = { currentScreen = it }
                    )
                    is Screen.PlantATree -> PlantATreeScreen(
                        onNavigate = { currentScreen = it }
                    )
                    is Screen.Report -> ReportScreen(
                        onNavigate = { currentScreen = it }
                    )
                }
            }
        }
    }
}
