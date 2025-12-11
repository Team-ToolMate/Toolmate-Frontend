package com.example.toolmate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.toolmate.ui.welcome.OnboardingScreen
import com.example.toolmate.ui.auth.LoginScreen
import com.example.toolmate.ui.auth.RegisterScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "onboarding"
    ) {
        composable("onboarding") {
            OnboardingScreen(
                onGetStartedClick = {
                    navController.navigate("login")
                },
                onSignInClick = {
                    navController.navigate("register")
                }
            )
        }
        composable("login") { LoginScreen() }
        composable("register") { RegisterScreen() }
    }
}