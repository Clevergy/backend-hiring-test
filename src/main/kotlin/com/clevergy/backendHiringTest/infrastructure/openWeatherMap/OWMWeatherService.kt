package com.clevergy.backendHiringTest.infrastructure.openWeatherMap

import com.clevergy.backendHiringTest.domain.weather.Weather
import com.clevergy.backendHiringTest.infrastructure.openWeatherMap.dto.OMWCurrentWeatherResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import java.time.LocalDate

@Service
class OWMWeatherService(
    private val config: OWMConfig,
) {
    private val restClient = RestClient.builder().requestFactory(SimpleClientHttpRequestFactory()).build()

    suspend fun getCurrentWeather(city: String): Weather? = withContext(Dispatchers.IO) {
        try {
            val response = restClient.get()
                .uri("${config.apiBaseUrl}/weather?q=$city&appid=${config.appId}")
                .retrieve()
                .body(OMWCurrentWeatherResponse::class.java)

            response?.let {
                Weather(
                    main = it.weather.main,
                    date = LocalDate.now()
                )
            }
        } catch (e: Exception){
            null
        }
    }
    suspend fun getWeatherForecast(city: String, date: LocalDate): Weather? = withContext(Dispatchers.IO) {
        // not relevant for this exercise
        null
    }
}
