package com.clevergy.backendHiringTest.application

import com.clevergy.backendHiringTest.infrastructure.openWeatherMap.OWMWeatherService
import org.springframework.stereotype.Service

@Service
class GetCurrentWeatherUseCase(
    private val weatherService: OWMWeatherService
) {
    suspend fun execute(city: String): String {
        val currentWeather = weatherService.getCurrentWeather(city)

        if (currentWeather?.main?.uppercase() == "CLEAR") {
            return "☀️"
        }

        return "☁️"
    }
}
