package com.clevergy.backendHiringTest.infrastructure.openWeatherMap.dto

data class OMWCurrentWeatherResponse(
    val weather: OMWCurrentWeatherResponseWeather
)
data class OMWCurrentWeatherResponseWeather(
    val main: String
)
