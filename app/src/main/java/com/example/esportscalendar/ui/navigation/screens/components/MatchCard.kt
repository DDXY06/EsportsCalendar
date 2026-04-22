package com.example.esportscalendar.ui.navigation.screens.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.esportscalendar.domain.models.Match
import java.time.format.DateTimeFormatter

@Composable
fun MatchCard(
    match: Match,
    fontColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy - HH:mm")
            val formattedDate = match.scheduledAt?.format(formatter) ?: "TBD"
            
            Text(
                text = formattedDate,
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                color = fontColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamDisplay(
                    teamName = match.team1?.name ?: "TBD",
                    imageUrl = match.team1?.imageUrl,
                    fontColor = fontColor
                )

                Text(
                    text = "VS",
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    color = fontColor
                )

                TeamDisplay(
                    teamName = match.team2?.name ?: "TBD",
                    imageUrl = match.team2?.imageUrl,
                    fontColor = fontColor
                )
            }
        }
    }
}

@Composable
fun TeamDisplay(
    teamName: String,
    imageUrl: String?,
    fontColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "$teamName logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = teamName,
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            color = fontColor
        )
    }
}
