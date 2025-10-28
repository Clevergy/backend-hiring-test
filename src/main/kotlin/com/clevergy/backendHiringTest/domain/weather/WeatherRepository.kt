package com.clevergy.backendHiringTest.domain.weather

interface WeatherRepository {
    fun save(weather: Weather)
}
