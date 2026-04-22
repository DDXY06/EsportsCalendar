package com.example.esportscalendar.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.esportscalendar.data.prefs.ThemePreferences
import com.example.esportscalendar.ui.navigation.screens.Cs2Screen
import com.example.esportscalendar.ui.navigation.screens.Dota2Screen
import com.example.esportscalendar.ui.navigation.screens.HomeScreen
import com.example.esportscalendar.ui.navigation.screens.LolScreen
import com.example.esportscalendar.ui.navigation.screens.SettingsScreen
import com.example.esportscalendar.ui.navigation.screens.ValorantScreen

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Valorant : Screen("valorant_screen")
    object Lol : Screen("lol_screen")
    object Cs2 : Screen("cs2_screen")
    object Dota2 : Screen("dota2_screen")
    object Settings : Screen("settings_screen")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    val context = LocalContext.current
    val themePreferences = remember { ThemePreferences(context) }
    val isDark by themePreferences.isDarkMode.collectAsState()

    var iconSelected by remember { mutableStateOf(true) }

    val backgroundColor = if (isDark) Color(0xFF1B1B22) else Color(0xFFF9F9FB)
    val surfaceColor = if (isDark) Color(0xFF282833) else Color.White
    val topBarTextColor = if (isDark) Color.White else Color.Black
    val iconColor = if (isDark) Color.LightGray else Color.DarkGray
    val selectedItemColor = if (isDark) Color.White else Color.Black
    val unselectedItemColor = if (isDark) Color.Gray else Color.DarkGray

    Scaffold(
        modifier = modifier,
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "eSports Hub",
                        color = topBarTextColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 35.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = backgroundColor,
                contentColor = iconColor,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio", fontSize = 10.sp) },
                    selected = iconSelected,
                    onClick = { navController.navigate(Screen.Home.route) {
                        iconSelected = true
                    } },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = selectedItemColor,
                        unselectedIconColor = unselectedItemColor,
                        selectedTextColor = selectedItemColor,
                        unselectedTextColor = unselectedItemColor,
                        indicatorColor = surfaceColor
                    )
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
                    label = { Text("Ajustes", fontSize = 10.sp) },
                    selected = !iconSelected,
                    onClick = { navController.navigate(Screen.Settings.route) {
                        iconSelected = false
                    } },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = selectedItemColor,
                        unselectedIconColor = unselectedItemColor,
                        selectedTextColor = selectedItemColor,
                        unselectedTextColor = unselectedItemColor,
                        indicatorColor = surfaceColor
                    )
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Screen.Home.route) {
                HomeScreen(
                    onNavigateToValorant = { navController.navigate(Screen.Valorant.route) },
                    onNavigateToLol = { navController.navigate(Screen.Lol.route) },
                    onNavigateToCs2 = { navController.navigate(Screen.Cs2.route) },
                    onNavigateToDota2 = { navController.navigate(Screen.Dota2.route) }
                )
            }
            composable(route = Screen.Settings.route) {
                SettingsScreen(themePreferences)
            }
            composable(route = Screen.Valorant.route) {
                ValorantScreen(
                    themePreferences = themePreferences,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(route = Screen.Lol.route) {
                LolScreen(
                    themePreferences = themePreferences,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(route = Screen.Cs2.route) {
                Cs2Screen(
                    themePreferences = themePreferences,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(route = Screen.Dota2.route) {
                Dota2Screen(
                    themePreferences = themePreferences,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}

