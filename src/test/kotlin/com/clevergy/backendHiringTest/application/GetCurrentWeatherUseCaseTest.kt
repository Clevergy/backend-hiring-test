package com.clevergy.backendHiringTest.application

import com.clevergy.backendHiringTest.domain.weather.Weather
import com.clevergy.backendHiringTest.infrastructure.openWeatherMap.OWMWeatherService
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.LocalDate

class GetCurrentWeatherUseCaseTest {

    private val weatherService: OWMWeatherService = mockk()
    private val useCase = GetCurrentWeatherUseCase(weatherService)

    @Test
    fun `returns sun when main is CLEAR (case-insensitive handled by use case)`() = runTest {
        // Given
        val weather = Weather(main = "CLEAR", date = LocalDate.now())
        coEvery { weatherService.getCurrentWeather("Madrid") } returns weather

        // When
        val result = useCase.execute("Madrid")

        // Then
        assertEquals("☀️", result)
    }

    @Test
    fun `returns cloud for any non-CLEAR weather`() = runTest {
        // Given
        val weather = Weather(main = "CLOUDS", date = LocalDate.now())
        coEvery { weatherService.getCurrentWeather("Madrid") } returns weather

        // When
        val result = useCase.execute("Madrid")

        // Then
        assertEquals("☁️", result)
    }
}
