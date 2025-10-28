package com.clevergy.backendHiringTest.application

import com.clevergy.backendHiringTest.domain.weather.Weather
import com.clevergy.backendHiringTest.domain.weather.WeatherRepository
import com.clevergy.backendHiringTest.infrastructure.openWeatherMap.OWMWeatherService
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import java.time.LocalDate

class GetWeatherForecastUseCaseTest {

    private val weatherService: OWMWeatherService = mockk()
    private val weatherRepository: WeatherRepository = mockk(relaxed = true)
    private val useCase = GetWeatherForecastUseCase(weatherService, weatherRepository)

    @Test
    fun `saves forecast when service returns weather for tomorrow`() = runTest {
        // Given
        val city = "Madrid"
        val tomorrow = LocalDate.now().plusDays(1)
        coEvery { weatherService.getWeatherForecast(city, tomorrow) } returns Weather(
            main = "CLEAR",
            date = tomorrow
        )

        // When
        useCase.execute(city)

        // Then
        verify(exactly = 1) {
            weatherRepository.save(match { it.main == "CLEAR" && it.date.isEqual(tomorrow) })
        }
    }

    @Test
    fun `does not save when service returns null`() = runTest {
        // Given
        val city = "Madrid"
        coEvery { weatherService.getWeatherForecast(city, any()) } returns null

        // When
        useCase.execute(city)

        // Then
        verify(exactly = 0) { weatherRepository.save(any()) }
    }
}
