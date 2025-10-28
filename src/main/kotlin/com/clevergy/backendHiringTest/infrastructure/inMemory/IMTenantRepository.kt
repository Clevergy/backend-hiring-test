package com.clevergy.backendHiringTest.infrastructure.inMemory

import com.clevergy.backendHiringTest.domain.tenant.Tenant
import com.clevergy.backendHiringTest.domain.tenant.TenantRepository
import org.springframework.stereotype.Service

@Service
class IMTenantRepository: TenantRepository {
  private val tenants =
      listOf(
          Tenant(
              id = "tenantId1",
              name = "Client1",
              apiKey = "apiKey1",
              config = emptyMap(),
          ),
          Tenant(
              id = "tenantId2",
              name = "Client2",
              apiKey = "apiKey2",
              config = emptyMap(),
          ),
      )

    override fun findById(id: String) = tenants.find { it.id == id }
    override fun findByApiKey(apiKey: String) = tenants.find { it.apiKey == apiKey }
}
