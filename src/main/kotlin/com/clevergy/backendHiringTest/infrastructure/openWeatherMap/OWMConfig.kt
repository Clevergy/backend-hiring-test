package com.clevergy.backendHiringTest.infrastructure.openWeatherMap

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("spring.application.open-weather-map")
data class OWMConfig(
    val apiBaseUrl: String,
    val appId: String,
)
