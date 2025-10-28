package com.clevergy.backendHiringTest.domain.tenant

interface TenantRepository {
    fun findById(id: String): Tenant?
    fun findByApiKey(apiKey: String): Tenant?
}
