package com.clevergy.backendHiringTest

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication
@ConfigurationPropertiesScan
class BackendHiringTestApplication

fun main(args: Array<String>) {
    runApplication<BackendHiringTestApplication>(*args)
}
