package com.clevergy.backendHiringTest.infrastructure.http

import com.clevergy.backendHiringTest.application.GetCurrentWeatherUseCase
import com.clevergy.backendHiringTest.domain.tenant.Tenant
import com.clevergy.backendHiringTest.domain.tenant.TenantRepository
import com.ninjasquad.springmockk.MockkBean
import io.mockk.coEvery
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@SpringBootTest
@AutoConfigureMockMvc
class WeatherControllerITTest {
  @Autowired lateinit var mockMvc: MockMvc

  @MockkBean lateinit var getCurrentWeatherUseCase: GetCurrentWeatherUseCase

  @MockkBean lateinit var tenantRepository: TenantRepository

  @Test
  fun `when call to health endpoint returns 200 and payload`() {
    mockMvc
        .perform(
            get("/health")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
        )
        .andExpect(status().isOk)
        .andExpect(content().string("Everything is OK"))
  }

  @Test
  fun `when call to get current weather endpoint returns 200 and payload`() {
    val tenant = Tenant("tenantId", "tenant", "test-api-key", emptyMap())
    coEvery { tenantRepository.findByApiKey("test-api-key") } returns tenant
    coEvery { getCurrentWeatherUseCase.execute("Madrid") } returns "☀️"
    val result =
        mockMvc
            .perform(
                get("/current-weather?city=Madrid")
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("X-API-KEY", "test-api-key")
                    .accept(MediaType.APPLICATION_JSON)
            )
            .andReturn()

    mockMvc
        .perform(MockMvcRequestBuilders.asyncDispatch(result))
        .andExpect(status().isOk)
        .andExpect(content().string("☀️"))
  }
}
