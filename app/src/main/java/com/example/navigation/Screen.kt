package com.example.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val label: String,
    val icon: ImageVector,
    val route: String
) {
    object Home : Screen("Домой", Icons.Default.Home, "home")
    object Settings : Screen("Настройки", Icons.Default.Settings, "settings")
    object Menu : Screen("Меню", Icons.Default.Menu, "menu")
}