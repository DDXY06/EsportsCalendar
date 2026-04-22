package com.example.esportscalendar.ui.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.esportscalendar.R
import com.example.esportscalendar.ui.navigation.screens.components.BigGameCard
import com.example.esportscalendar.ui.navigation.screens.components.SmallGameCard

@Composable
fun HomeScreen(
    onNavigateToValorant: () -> Unit,
    onNavigateToLol: () -> Unit,
    onNavigateToCs2: () -> Unit,
    onNavigateToDota2: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(30.dp))
            BigGameCard(
                title = "League of Legends",
                buttonText = "Ver Calendario LEC",
                gradientColors = listOf(Color(0xFF0F5A6F), Color(0xFF1B2333)),
                onClick = onNavigateToLol,
                gameIcon = R.drawable.lol_icon
            )
        }

        item {
            Spacer(modifier = Modifier.height(30.dp))
            BigGameCard(
                title = "Valorant",
                buttonText = "Ver Calendario VCT",
                gradientColors = listOf(Color(0xFFFF4655), Color(0xFF7B1728)),
                onClick = onNavigateToValorant,
                gameIcon = R.drawable.valorant_icon
            )
        }
        item {
            Spacer(modifier = Modifier.height(30.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    SmallGameCard(
                        title = "Counter-Strike 2",
                        gradientColors = listOf(Color(0xFFD97706), Color(0xFF6B3A03)),
                        gameIcon = R.drawable.cs2_icon,
                        onClick = onNavigateToCs2
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    SmallGameCard(
                        title = "Dota 2",
                        gradientColors = listOf(Color(0xFF4F46E5), Color(0xFF282375)),
                        gameIcon = R.drawable.d2_icon,
                        onClick = onNavigateToDota2
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

