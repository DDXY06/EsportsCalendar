package com.example.esportscalendar.ui.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esportscalendar.data.prefs.ThemePreferences

@Composable
fun SettingsScreen(themePreferences: ThemePreferences) {
    val isDark by themePreferences.isDarkMode.collectAsState()
    val fontColor = if (isDark) Color.White else Color.Black

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(text = "Ajustes", fontWeight = FontWeight.Bold, fontSize = 50.sp, color = fontColor)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Modo Oscuro", fontWeight = FontWeight.Bold, fontSize = 25.sp, color = fontColor)
            
            Switch(
                checked = isDark,
                onCheckedChange = { themePreferences.setDarkMode(it) }
            )
        }
    }
}
