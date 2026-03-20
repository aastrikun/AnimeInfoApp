package com.example.animeinfoapp.models

import com.google.gson.annotations.SerializedName

// Этот класс описывает одно аниме (поля, которые мы будем показывать)
data class AnimeData(
    @SerializedName("mal_id") val id: Int,
    val title: String,
    val type: String,
    val episodes: Int?,
    val status: String,
    val score: Double?,
    val synopsis: String?,
    val year: Int?,
    val season: String?
)

// Этот класс описывает весь ответ от API, где основная информация лежит в поле "data"
data class AnimeResponse(
    val data: AnimeData
)