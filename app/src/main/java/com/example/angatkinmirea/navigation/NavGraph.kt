package com.example.angatkinmirea.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.angatkinmirea.presentation.articles.ArticlesScreen
import com.example.angatkinmirea.presentation.auth.LoginScreen
import com.example.angatkinmirea.presentation.auth.RegisterScreen
import com.example.angatkinmirea.presentation.home.HomeScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onGoToRegister = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onGoToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("articles") {
            ArticlesScreen()
        }
    }
}