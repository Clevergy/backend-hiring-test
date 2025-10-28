package com.clevergy.backendHiringTest.infrastructure.http.security

import com.clevergy.backendHiringTest.domain.tenant.TenantRepository
import jakarta.servlet.http.HttpServletRequest
import org.springframework.core.MethodParameter
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Component
import org.springframework.web.bind.MissingRequestHeaderException
import org.springframework.web.bind.support.WebDataBinderFactory
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.method.support.ModelAndViewContainer
import org.springframework.web.server.ResponseStatusException

@Component
class TenantConfigArgumentResolver(
    private val tenantRepository: TenantRepository
) : HandlerMethodArgumentResolver {

    companion object {
        const val API_KEY_HEADER = "X-API-KEY"
    }

    override fun supportsParameter(parameter: MethodParameter): Boolean {
        val hasAnnotation = parameter.hasParameterAnnotation(TenantConfigParam::class.java)
        val isMap = Map::class.java.isAssignableFrom(parameter.parameterType)
        return hasAnnotation && isMap
    }

    override fun resolveArgument(
        parameter: MethodParameter,
        mavContainer: ModelAndViewContainer?,
        webRequest: NativeWebRequest,
        binderFactory: WebDataBinderFactory?
    ): Any? {
        val request: HttpServletRequest = webRequest.getNativeRequest(HttpServletRequest::class.java)
            ?: throw ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Cannot access request")

        val apiKey = request.getHeader(API_KEY_HEADER)
            ?: throw MissingRequestHeaderException(API_KEY_HEADER, parameter)

        val tenant = tenantRepository.findByApiKey(apiKey)
            ?: throw ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid API key")

        return tenant.config
    }
}
