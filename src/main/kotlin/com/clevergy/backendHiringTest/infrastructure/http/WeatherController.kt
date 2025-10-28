package com.clevergy.backendHiringTest.infrastructure.http

import com.clevergy.backendHiringTest.application.GetCurrentWeatherUseCase
import com.clevergy.backendHiringTest.infrastructure.http.security.TenantConfigParam
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/")
class WeatherController(
    private val getCurrentWeatherUseCase: GetCurrentWeatherUseCase
) {

    @RequestMapping("/health")
    fun health() = "Everything is OK"

    @RequestMapping("/current-weather")
    suspend fun currentWeather(
        @RequestParam("city") city: String,
        // @TenantConfigParam config: Map<String, String>
    ): String {
        // val provider = config["param"]
        return getCurrentWeatherUseCase.execute(city)
    }
}
