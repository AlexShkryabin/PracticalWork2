package com.example.practice2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Простой главный экран с двумя текстами и двумя кнопками
 * - TextField для имени (локальное состояние)
 * - Текст со счетчиком
 * - Кнопка "+1" увеличивает счетчик
 * - Кнопка "Открыть детали" переходит на второй экран, передавая count
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenDetails: (Int) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var count by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Практика 2: Две страницы") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { count++ }) {
                Icon(Icons.Default.Add, contentDescription = "+1")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Здравствуйте!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Введите имя (необязательно)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Text(
                text = "Счетчик: $count",
                style = MaterialTheme.typography.titleLarge
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(onClick = { count++ }) {
                    Text("Увеличить")
                }
                Button(onClick = { onOpenDetails(count) }) {
                    Text("Открыть детали")
                }
            }

            // Подсказка для студентов
            Text(
                text = "Задания: добавьте кнопку сброса, переключатель видимости текста, передайте имя на второй экран.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
