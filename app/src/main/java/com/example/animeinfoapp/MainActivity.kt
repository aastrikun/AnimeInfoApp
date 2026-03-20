package com.example.animeinfoapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.animeinfoapp.viewmodels.AnimeViewModel

class MainActivity : AppCompatActivity() {

    // Получаем экземпляр ViewModel
    private val animeViewModel: AnimeViewModel by viewModels()

    // Элементы UI
    private lateinit var editTextId: EditText
    private lateinit var buttonFetch: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var scrollViewInfo: ScrollView
    private lateinit var textViewError: TextView
    private lateinit var textViewTitle: TextView
    private lateinit var textViewType: TextView
    private lateinit var textViewEpisodes: TextView
    private lateinit var textViewStatus: TextView
    private lateinit var textViewScore: TextView
    private lateinit var textViewYearSeason: TextView
    private lateinit var textViewSynopsis: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация View
        findViews()

        // Устанавливаем слушатель на кнопку
        buttonFetch.setOnClickListener {
            val idText = editTextId.text.toString()
            if (idText.isNotEmpty()) {
                val id = idText.toInt()
                animeViewModel.fetchAnime(id)
            } else {
                Toast.makeText(this, "Введите ID аниме", Toast.LENGTH_SHORT).show()
            }
        }

        // Наблюдаем за изменениями в ViewModel
        observeViewModel()
    }

    private fun findViews() {
        editTextId = findViewById(R.id.editTextAnimeId)
        buttonFetch = findViewById(R.id.buttonFetch)
        progressBar = findViewById(R.id.progressBar)
        scrollViewInfo = findViewById(R.id.scrollViewInfo)
        textViewError = findViewById(R.id.textViewError)
        textViewTitle = findViewById(R.id.textViewTitle)
        textViewType = findViewById(R.id.textViewType)
        textViewEpisodes = findViewById(R.id.textViewEpisodes)
        textViewStatus = findViewById(R.id.textViewStatus)
        textViewScore = findViewById(R.id.textViewScore)
        textViewYearSeason = findViewById(R.id.textViewYearSeason)
        textViewSynopsis = findViewById(R.id.textViewSynopsis)
    }

    private fun observeViewModel() {
        // Наблюдатель за индикатором загрузки
        animeViewModel.isLoading.observe(this, Observer { isLoading ->
            if (isLoading) {
                progressBar.visibility = View.VISIBLE
                scrollViewInfo.visibility = View.GONE
                textViewError.visibility = View.GONE
            } else {
                progressBar.visibility = View.GONE
            }
        })

        // Наблюдатель за данными об аниме
        animeViewModel.anime.observe(this, Observer { animeData ->
            if (animeData != null) {
                // Заполняем текстовые поля
                textViewTitle.text = "Название: ${animeData.title}"
                textViewType.text = "Тип: ${animeData.type ?: "N/A"}"
                textViewEpisodes.text = "Эпизоды: ${animeData.episodes ?: "N/A"}"
                textViewStatus.text = "Статус: ${animeData.status ?: "N/A"}"
                textViewScore.text = "Рейтинг: ${animeData.score ?: "N/A"}"
                val yearSeason = buildString {
                    if (animeData.year != null) append(animeData.year)
                    if (animeData.season != null) {
                        if (isNotEmpty()) append(" ")
                        append(animeData.season)
                    }
                }
                textViewYearSeason.text = "Год/Сезон: $yearSeason"
                textViewSynopsis.text = animeData.synopsis ?: "Сюжет отсутствует."

                // Показываем блок информации, скрываем ошибку
                scrollViewInfo.visibility = View.VISIBLE
                textViewError.visibility = View.GONE
            } else {
                scrollViewInfo.visibility = View.GONE
            }
        })

        // Наблюдатель за ошибками
        animeViewModel.errorMessage.observe(this, Observer { errorMsg ->
            if (errorMsg != null) {
                textViewError.text = errorMsg
                textViewError.visibility = View.VISIBLE
                scrollViewInfo.visibility = View.GONE
            } else {
                textViewError.visibility = View.GONE
            }
        })
    }
}