package com.example.practice2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.practice2.screens.DetailsScreen
import com.example.practice2.screens.HomeScreen

/**
 * Минимальная навигация между двумя экранами
 */
@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Главный экран
        composable(route = Screen.Home.route) {
            HomeScreen(
                onOpenDetails = { count ->
                    navController.navigate(Screen.Details.createRoute(count))
                }
            )
        }

        // Экран деталей со счетчиком
        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument("count") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val count = backStackEntry.arguments?.getInt("count") ?: 0
            DetailsScreen(
                count = count,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
