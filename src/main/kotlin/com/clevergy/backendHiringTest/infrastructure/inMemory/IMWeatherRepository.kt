package com.clevergy.backendHiringTest.infrastructure.inMemory

import com.clevergy.backendHiringTest.domain.weather.Weather
import com.clevergy.backendHiringTest.domain.weather.WeatherRepository
import org.springframework.stereotype.Service

@Service
class IMWeatherRepository: WeatherRepository {
    override fun save(weather: Weather) {
        // not relevant for this implementation
    }
}
