package com.example.esportscalendar.ui.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esportscalendar.data.api.PandaScoreApi
import com.example.esportscalendar.data.api.PandaScoreMatchDto
import com.example.esportscalendar.domain.models.EsportsTitle
import com.example.esportscalendar.domain.models.Match
import com.example.esportscalendar.domain.models.Team
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

sealed class MatchesState {
    object Loading : MatchesState()
    data class Success(val matches: List<Match>) : MatchesState()
    data class Error(val message: String) : MatchesState()
}

class EsportsViewModel : ViewModel() {
    private val apiToken = "ewnOATbWH3IiA_DWvJSA9dk-1I6Hls0lQHa6qMPdcxlcuvsNgCI"

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.pandascore.co/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val pandaScoreApi = retrofit.create(PandaScoreApi::class.java)

    private val _lolMatches = MutableStateFlow<MatchesState>(MatchesState.Loading)
    val lolMatches: StateFlow<MatchesState> = _lolMatches.asStateFlow()

    private val _valorantMatches = MutableStateFlow<MatchesState>(MatchesState.Loading)
    val valorantMatches: StateFlow<MatchesState> = _valorantMatches.asStateFlow()

    private val _cs2Matches = MutableStateFlow<MatchesState>(MatchesState.Loading)
    val cs2Matches: StateFlow<MatchesState> = _cs2Matches.asStateFlow()

    private val _dota2Matches = MutableStateFlow<MatchesState>(MatchesState.Loading)
    val dota2Matches: StateFlow<MatchesState> = _dota2Matches.asStateFlow()

    fun fetchLolMatches() {
        _lolMatches.value = MatchesState.Loading
        viewModelScope.launch {
            try {
                val leagueId = EsportsTitle.LEAGUE_OF_LEGENDS.pandaScoreLeagueId ?: return@launch
                
                val now = ZonedDateTime.now(ZoneOffset.UTC)
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
                val currentStr = now.format(formatter)
                val dateRange = "$currentStr,2026-12-31T23:59:59Z"

                val dtos = pandaScoreApi.getMatchesByLeagueAndYear(apiToken, leagueId, dateRange)
                _lolMatches.value = MatchesState.Success(mapDtosToDomain(dtos))
            } catch (e: Exception) {
                Log.e("EsportsViewModel", "Error al buscar partidos", e)
                _lolMatches.value = MatchesState.Error("Error al cargar los datos")
            }
        }
    }

    fun fetchValorantMatches() {
        _valorantMatches.value = MatchesState.Loading
        viewModelScope.launch {
            try {
                val leagueId = EsportsTitle.VALORANT.pandaScoreLeagueId ?: return@launch
                val now = ZonedDateTime.now(ZoneOffset.UTC)
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
                val currentStr = now.format(formatter)
                val dateRange = "$currentStr,2026-12-31T23:59:59Z"

                val dtos = pandaScoreApi.getMatchesByLeagueAndYear(apiToken, leagueId, dateRange)
                _valorantMatches.value = MatchesState.Success(mapDtosToDomain(dtos))
            } catch (e: Exception) {
                Log.e("EsportsViewModel", "Error al buscar partidos", e)
                _valorantMatches.value = MatchesState.Error("Error al cargar los datos")
            }
        }
    }

    fun fetchCs2Matches() {
        _cs2Matches.value = MatchesState.Loading
        viewModelScope.launch {
            try {
                val leagueId = EsportsTitle.CS2.pandaScoreLeagueId ?: return@launch
                val now = ZonedDateTime.now(ZoneOffset.UTC)
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
                val currentStr = now.format(formatter)
                val dateRange = "$currentStr,2026-12-31T23:59:59Z"

                val dtos = pandaScoreApi.getMatchesByLeagueAndYear(apiToken, leagueId, dateRange)
                _cs2Matches.value = MatchesState.Success(mapDtosToDomain(dtos))
            } catch (e: Exception) {
                Log.e("EsportsViewModel", "Error al buscar partidos", e)
                _cs2Matches.value = MatchesState.Error("Error al cargar los datos")
            }
        }
    }

    fun fetchDota2Matches() {
        _dota2Matches.value = MatchesState.Loading
        viewModelScope.launch {
            try {
                val tournamentId = 132654L
                val now = ZonedDateTime.now(ZoneOffset.UTC)
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")
                val currentStr = now.format(formatter)
                val dateRange = "$currentStr,2026-12-31T23:59:59Z"

                val dtos = pandaScoreApi.getMatchesByGameAndTournament(apiToken, "dota2", tournamentId, dateRange)
                _dota2Matches.value = MatchesState.Success(mapDtosToDomain(dtos))
            } catch (e: Exception) {
                Log.e("EsportsViewModel", "Error al buscar partidos", e)
                _dota2Matches.value = MatchesState.Error("Error al cargar los datos")
            }
        }
    }

    private fun mapDtosToDomain(dtos: List<PandaScoreMatchDto>): List<Match> {
        return dtos.map { dto ->
            val team1Dto = dto.opponents?.getOrNull(0)?.opponent
            val team2Dto = dto.opponents?.getOrNull(1)?.opponent

            Match(
                scheduledAt = try {
                    dto.beginAt?.let { ZonedDateTime.parse(it) }
                } catch (e: Exception) { null },
                team1 = team1Dto?.let { Team(it.name, it.imageUrl) },
                team2 = team2Dto?.let { Team(it.name, it.imageUrl) }
            )
        }
    }
}
