package com.clevergy.backendHiringTest.infrastructure.pubsub

data class WeatherForecastMessage(
    val city: String,
    val tenantId: String,
)

class PSWeatherForecastConsumer(
) {
    // we do not care about how the subscription is connected to messaging.
    // we can assume that, somehow, a message will come

    suspend fun consume(message: WeatherForecastMessage) {

    }
}
