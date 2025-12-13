package com.example.toolmate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.toolmate.ui.onboarding.OnboardingScreen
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
                    navController.navigate("register")
                },
                onSignInClick = {
                    navController.navigate("login")
                }

            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.navigate("onboarding")
                }
            )
        }
        composable("login"){
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate("register")
                },
                onForgotPasswordClick = {
                    navController.navigate("forgotPassword")
                }
            )
        }
    }


}