package com.example.practice2.navigation

/**
 * Простые экраны для практики №2
 *
 * Цель: минимальная навигация между двумя экранами без сложных данных
 */
sealed class Screen(val route: String) {
    // Главный экран
    object Home : Screen("home")

    // Экран деталей с одним параметром (счетчик)
    object Details : Screen("details/{count}") {
        fun createRoute(count: Int) = "details/$count"
    }
}
