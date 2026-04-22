package com.example.esportscalendar.data.api

import com.google.gson.annotations.SerializedName

data class PandaScoreMatchDto(
    @SerializedName("begin_at") val beginAt: String?,
    @SerializedName("status") val status: String,
    @SerializedName("opponents") val opponents: List<OpponentWrapperDto>?,
    @SerializedName("tournament") val tournament: TournamentDto?
)

data class OpponentWrapperDto(
    @SerializedName("opponent") val opponent: OpponentDto
)

data class OpponentDto(
    @SerializedName("name") val name: String,
    @SerializedName("image_url") val imageUrl: String?
)

data class TournamentDto(
    @SerializedName("name") val name: String,
)
