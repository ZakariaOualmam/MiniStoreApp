package com.example.myapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.myapp.screens.*
import com.example.myapp.viewmodel.UserViewModel

@Composable
fun AppNav() {

    val navController = rememberNavController()
    val userVM: UserViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController, userVM)
        }

        composable("create") {
            CreateAccountScreen(navController, userVM)
        }

        composable("store") {
            StoreScreen(navController, userVM)
        }

        composable("profile") {
            ProfileScreen(userVM)
        }
    }
}
