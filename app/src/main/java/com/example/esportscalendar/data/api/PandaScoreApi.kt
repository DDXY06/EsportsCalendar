package com.example.esportscalendar.data.api

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface PandaScoreApi {

    @GET("matches")
    suspend fun getMatchesByLeagueAndYear(
        @Header("Authorization") token: String,
        @Query("filter[league_id]") leagueId: Long,
        @Query("range[begin_at]") dateRange: String = "2026-01-01T00:00:00Z,2026-12-31T23:59:59Z",
        @Query("sort") sort: String = "begin_at"
    ): List<PandaScoreMatchDto>

    @GET("{game}/matches")
    suspend fun getMatchesByGameAndTournament(
        @Header("Authorization") token: String,
        @retrofit2.http.Path("game") game: String,
        @Query("filter[tournament_id]") tournamentId: Long,
        @Query("range[begin_at]") dateRange: String,
        @Query("sort") sort: String = "begin_at"
    ): List<PandaScoreMatchDto>
}
