package com.example.animeinfoapp.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeinfoapp.models.AnimeData
import com.example.animeinfoapp.repositories.AnimeRepository
import kotlinx.coroutines.launch

class AnimeViewModel : ViewModel() {

    private val repository = AnimeRepository()

    // LiveData для данных аниме (недоступно для изменения извне)
    private val _anime = MutableLiveData<AnimeData?>()
    val anime: LiveData<AnimeData?> = _anime

    // LiveData для индикатора загрузки
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    // LiveData для сообщений об ошибках
    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    // Функция для загрузки аниме по ID
    fun fetchAnime(id: Int) {
        // Проверяем корректность ID
        if (id <= 0) {
            _errorMessage.value = "Пожалуйста, введите корректный ID"
            return
        }

        // Запускаем корутину в области видимости ViewModel
        viewModelScope.launch {
            _isLoading.value = true      // Показываем прогресс
            _errorMessage.value = null   // Сбрасываем предыдущую ошибку
            _anime.value = null          // Сбрасываем предыдущие данные

            try {
                val result = repository.getAnime(id)
                if (result != null) {
                    _anime.value = result
                } else {
                    _errorMessage.value = "Аниме с ID $id не найдено или ошибка сети"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Ошибка: ${e.message}"
            } finally {
                _isLoading.value = false // Скрываем прогресс
            }
        }
    }

    // Очистка сообщения об ошибке (можно вызвать, когда пользователь его увидел)
    fun clearError() {
        _errorMessage.value = null
    }
}