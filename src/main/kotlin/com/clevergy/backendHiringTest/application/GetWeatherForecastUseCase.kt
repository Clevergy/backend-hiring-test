package com.clevergy.backendHiringTest.application

import com.clevergy.backendHiringTest.domain.weather.WeatherRepository
import com.clevergy.backendHiringTest.infrastructure.openWeatherMap.OWMWeatherService
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class GetWeatherForecastUseCase(
    private val weatherService: OWMWeatherService,
    private val weatherRepository: WeatherRepository
) {
    suspend fun execute(city: String) {
        val forecastDate = LocalDate.now().plusDays(1)
        val forecastWeather = weatherService.getWeatherForecast(city, forecastDate) ?: return

        weatherRepository.save(forecastWeather)
    }
}
