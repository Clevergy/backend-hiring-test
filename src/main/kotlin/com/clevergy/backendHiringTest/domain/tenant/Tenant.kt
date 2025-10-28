package com.clevergy.backendHiringTest.domain.tenant

data class Tenant(
    val id: String,
    val name: String,
    val apiKey: String,
    val config: Map<String, String>
)