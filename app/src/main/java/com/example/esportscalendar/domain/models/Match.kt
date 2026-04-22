package com.example.esportscalendar.domain.models

import java.time.ZonedDateTime

data class Match(
    val scheduledAt: ZonedDateTime?,
    val team1: Team?,
    val team2: Team?
)

data class Team(
    val name: String,
    val imageUrl: String?
)
