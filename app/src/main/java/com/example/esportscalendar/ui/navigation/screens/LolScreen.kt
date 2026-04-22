package com.example.esportscalendar.ui.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.esportscalendar.data.prefs.ThemePreferences
import com.example.esportscalendar.ui.navigation.screens.components.MatchCard
import com.example.esportscalendar.ui.viewmodels.EsportsViewModel
import com.example.esportscalendar.ui.viewmodels.MatchesState

@Composable
fun LolScreen(
    viewModel: EsportsViewModel = viewModel(),
    themePreferences: ThemePreferences,
    onNavigateBack: () -> Unit
) {
    val isDark by themePreferences.isDarkMode.collectAsState()
    val fontColor = if (isDark) Color.White else Color.Black

    val matchesState by viewModel.lolMatches.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchLolMatches()
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = onNavigateBack) {
                Text("Back")
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "League of Legends Matches", 
                fontWeight = FontWeight.Bold, 
                fontSize = 25.sp, 
                color = fontColor,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = { viewModel.fetchLolMatches() }) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh",
                    tint = fontColor
                )
            }
        }

        when (val state = matchesState) {
            is MatchesState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = fontColor)
                }
            }
            is MatchesState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = state.message,
                            color = fontColor,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(16.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.fetchLolMatches() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
            is MatchesState.Success -> {
                if (state.matches.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No hay partidos programados", color = fontColor, textAlign = TextAlign.Center)
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(state.matches) { match ->
                            MatchCard(match = match, fontColor = fontColor)
                        }
                    }
                }
            }
        }
    }
}
