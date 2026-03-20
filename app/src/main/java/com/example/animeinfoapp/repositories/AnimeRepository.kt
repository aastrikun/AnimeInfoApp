package com.example.animeinfoapp.repositories

import com.example.animeinfoapp.models.AnimeData
import com.example.animeinfoapp.network.RetrofitClient
import java.io.IOException

class AnimeRepository {

    suspend fun getAnime(animeId: Int): AnimeData? {
        return try {
            val response = RetrofitClient.api.getAnimeById(animeId)
            response.data // возвращаем объект с данными аниме
        } catch (e: IOException) {
            // Ошибка сети (нет интернета, таймаут и т.д.)
            println("Network error: ${e.message}")
            null
        } catch (e: Exception) {
            // Другие ошибки (например, 404 - аниме не найдено)
            println("Error: ${e.message}")
            null
        }
    }
}