# Практическая работа №2: Две простые страницы на Jetpack Compose

**Цель:** сделать шаг чуть сложнее первой практики, познакомиться с базовым состоянием и простой навигацией между экранами.

---

## 🚀 Быстрый старт

### 1. Откройте и запустите
1. Откройте папку `Practice2` в Android Studio
2. Дождитесь Gradle Sync
3. Выберите устройство/эмулятор и нажмите ▶️ `Run 'app'`

**Ожидаемое поведение:**
- На экране Home есть текст, поле ввода имени, счётчик и кнопки
- Кнопка «Открыть детали» переходит на экран Details и передаёт число

### 2. Структура проекта

```
app/src/main/java/com/example/practice2/
├── MainActivity.kt           # Точка входа + тема + NavHost
├── navigation/
│   ├── Screen.kt             # Роуты: home, details/{count}
│   └── Navigation.kt         # NavHost и аргументы навигации
└── screens/
    ├── HomeScreen.kt         # Счётчик, имя, кнопки (тут вносить изменения)
    └── DetailsScreen.kt      # Показ переданного count (тут вносить изменения)
```

**Основные файлы для редактирования:** `HomeScreen.kt` и `DetailsScreen.kt`

### 3. Если что-то не собирается
- Build → Clean Project; затем Rebuild Project
- File → Sync Project with Gradle Files
- Проверьте импорты в начале файла

---

## 📋 Задания

### Что должно получиться
Приложение из двух экранов:
1. **Главный экран (Home)** — текст(ы), поле ввода, две кнопки, счетчик
2. **Экран деталей (Details)** — показывает переданное число и кнопку «Назад»


**В файле `HomeScreen.kt`:**
- [ ] Добавьте кнопку «Сбросить» рядом с «Увеличить», чтобы устанавливать счетчик в 0
- [ ] Добавьте Checkbox «Показать приветствие» и скрывайте/показывайте текст приветствия вверху в зависимости от состояния
- [ ] Сделайте кнопку «Открыть детали» неактивной (disabled), если счетчик равен 0

**В файле `DetailsScreen.kt`:**
- [ ] Добавьте вторую кнопку внутри контента: «Назад», которая вызывает `onBack()` (помимо стрелки в AppBar)
- [ ] Измените текст Snackbar так, чтобы он показывал «Вы передали число: X» (X — значение счетчика)

### Дополнительно
- [ ] Сделайте так, чтобы счетчик сохранялся при повороте экрана с помощью `rememberSaveable`
- [ ] Передайте на экран деталей ещё и имя пользователя (String) и отобразите его — вам нужно будет изменить маршрут, добавить `navArgument` с `StringType` и передавать строку при навигации
- [ ] Добавьте простую визуальную логику: если `count` чётный — цвет текста зелёный, если нечётный — красный
- [ ] Добавьте диалог «Подтвердить сброс» перед обнулением счётчика

---

## 💡 Полезно знать

### Базовое состояние в Compose
```kotlin
var count by remember { mutableStateOf(0) }
```

### Сохранение при повороте
```kotlin
var count by rememberSaveable { mutableStateOf(0) }
```

### Навигация с параметром
```kotlin
// В Navigation.kt уже настроено:
navArgument("count") { type = NavType.IntType }

// Переход:
navController.navigate(Screen.Details.createRoute(count))
```

### Checkbox
```kotlin
var checked by remember { mutableStateOf(false) }
Checkbox(checked = checked, onCheckedChange = { checked = it })
```

### Disabled кнопка
```kotlin
Button(
    onClick = { /* ... */ },
    enabled = count > 0  // или любое другое условие
) {
    Text("Кнопка")
}
```

### AlertDialog
```kotlin
var showDialog by remember { mutableStateOf(false) }

if (showDialog) {
    AlertDialog(
        onDismissRequest = { showDialog = false },
        title = { Text("Подтвердите") },
        text = { Text("Вы уверены?") },
        confirmButton = {
            TextButton(onClick = {
                // действие
                showDialog = false
            }) {
                Text("Да")
            }
        },
        dismissButton = {
            TextButton(onClick = { showDialog = false }) {
                Text("Отмена")
            }
        }
    )
}
```

---

## 🤔 Контрольные вопросы

Подготовьтесь ответить на защите:

1. Что делает `@Composable`?
2. Чем `remember` отличается от `rememberSaveable`?
3. Как передать параметр (Int) на другой экран?
4. Что делает `Scaffold` и `TopAppBar`?
5. Как сделать кнопку неактивной в Material3?
6. Для чего нужен `Modifier`?
7. Что такое перекомпозиция?

---
