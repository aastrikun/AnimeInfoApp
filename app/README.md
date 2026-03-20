# AnimeInfoApp

Простое Android-приложение для получения информации об аниме по ID с использованием публичного API [Jikan](https://jikan.moe).

## Функциональность
- Ввод ID аниме (например, 1, 21, 1535)
- Отображение:
    - Названия
    - Типа (TV, Movie, OVA и т.д.)
    - Количества эпизодов
    - Статуса
    - Рейтинга (score)
    - Года и сезона выхода
    - Сюжета (synopsis)

## Технологии
- **Kotlin** – язык программирования
- **MVVM** – архитектурный паттерн
- **ViewModel + LiveData** – управление состоянием UI
- **Coroutines** – асинхронные запросы
- **Retrofit + Gson** – работа с сетью и JSON
- **Jikan API** – бесплатное REST API для MyAnimeList

## Требования
- **Android Studio Iguana 2025.1.1** или новее
- **Android SDK API 24+** (Android 7.0 и выше)
- **JDK 17** (включена в Android Studio)
- Активное интернет-соединение (для запросов к API)

Скриншоты
![img.png](img.pn100
![img_1.png](img_1.png)