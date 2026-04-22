package com.example.esportscalendar.domain.models

/**
 * Enum representing the games supported in the app and their major European Leagues.
 */
enum class EsportsTitle(val defaultLeagueName: String, val pandaScoreGameId: Long, val pandaScoreLeagueId: Long? = null) {
    LEAGUE_OF_LEGENDS(
        defaultLeagueName = "LEC",
        pandaScoreGameId = 1L,
        pandaScoreLeagueId = 4197L
    ),
    VALORANT(
        defaultLeagueName = "VCT EMEA",
        pandaScoreGameId = 26L,
        pandaScoreLeagueId = 4531L
    ),

    CS2(
    defaultLeagueName = "",
    pandaScoreGameId = 3L,
    pandaScoreLeagueId = 5244L
    )
}
