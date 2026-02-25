package com.example.apitesting.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.apitesting.ui.screens.LoginScreen
import com.example.apitesting.ui.screens.NotesEditScreen
import com.example.apitesting.ui.screens.NotesScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.NOTES) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.NOTES) {
            NotesScreen(navController=navController)

        }
        composable(Routes.DETAIL+"/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType }
        )) {
            val id = it.arguments?.getInt("id")
            NotesEditScreen(id=id!!,navController=navController)
        }
    }
}