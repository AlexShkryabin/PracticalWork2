package com.example.practice2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.practice2.navigation.AppNavigation
import com.example.practice2.ui.theme.Practice2Theme

/**
 * Главная активность приложения
 * 
 * Практическая работа: Двухстраничное приложение на Jetpack Compose
 * 
 * Описание:
 * Это заготовка для простого приложения со списком пользователей и экраном деталей.
 * 
 * Структура проекта:
 * - data/ - модели данных и репозиторий
 * - navigation/ - настройка навигации между экранами
 * - screens/ - UI экраны приложения
 * - ui/theme/ - тема оформления приложения
 * 
 * Задания для студентов:
 * 1. Изучите структуру проекта и код каждого файла
 * 2. Выполните TODO задания в каждом файле
 * 3. Добавьте новые функции по своему усмотрению
 * 4. Улучшите дизайн приложения
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practice2Theme {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}