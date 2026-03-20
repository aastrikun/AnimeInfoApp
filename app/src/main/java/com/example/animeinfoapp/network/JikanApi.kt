package com.example.animeinfoapp.network

import com.example.animeinfoapp.models.AnimeResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface JikanApi {
    @GET("anime/{id}")
    suspend fun getAnimeById(@Path("id") id: Int): AnimeResponse
}