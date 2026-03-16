package com.dtech.timepadintegrationservice.configuration

import com.dtech.timepadintegrationservice.component.exceptions.timepadExceptions.TimepadResponseErrorHandler
import org.slf4j.Logger
import org.slf4j.MDC
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.web.client.RestClient
import java.time.Duration
import java.util.UUID

@Configuration
class RestClientConfig(
    val timepad: TimepadConnectionConfig,
    val log: Logger,
    val timepadResponseErrorHandler: TimepadResponseErrorHandler,
) {
    @Bean
    fun restClient(): RestClient {
        val factory = SimpleClientHttpRequestFactory().apply {
            setConnectTimeout(Duration.ofSeconds(timepad.connectTimeout))
            setReadTimeout(Duration.ofSeconds(timepad.readTimeout))
        }
        return RestClient.builder()
            .requestFactory(factory)
            .defaultStatusHandler(timepadResponseErrorHandler)
            .baseUrl(timepad.baseUrl)
            .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer ${timepad.token}")
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .requestInterceptor { request, body, execution ->
                val startTime = System.currentTimeMillis()
                val requestId = MDC.get("request_id") ?: UUID.randomUUID().toString()
                val correlationId = MDC.get("correlation_id") ?: requestId
                val secretRemovedUrl = removeSecretsFromUrl(request.uri.toString())
                request.headers.add("X-Request-ID", requestId)
                request.headers.add("X-Correlation-ID", correlationId)

                log.debug(
                    "Outgoing request: " +
                            "method = ${request.method}, " +
                            "url = $secretRemovedUrl, " +
                            "requestId = $requestId, " +
                            "correlationId = $correlationId"
                )

                try {
                    val response = execution.execute(request, body)
                    val duration = System.currentTimeMillis() - startTime

                    log.debug(
                        "Request completed: " +
                                "method= ${request.method}, " +
                                "url= $secretRemovedUrl, " +
                                "status= ${response.statusCode}, " +
                                "latency= $duration ms, " +
                                "requestId= $requestId"
                    )

                    response

                } catch (e: Exception){
                    val duration = System.currentTimeMillis() - startTime

                    log.warn(
                        "Request failed: " +
                                "method= ${request.method}, " +
                                "url= $secretRemovedUrl, " +
                                "latency= $duration ms, " +
                                "requestId= $requestId"
                    )
                    throw e
                }
            }
            .build()
    }

    private fun removeSecretsFromUrl(rawUrl: String): String {
        var cleanUrl = rawUrl
        val tokenPatterns = setOf(
            "token", "access_token", "refresh_token", "api_key", "apikey",
            "secret", "client_secret", "authorization", "auth"
        )

        tokenPatterns.forEach { param ->
            cleanUrl = cleanUrl.replace(Regex(
                "([?&])$param=([^&]*)"),
                "$1$param=***")
            .replace(Regex(
                "/$param/([^/?#]*)"),
                "/$param/***")
        }
        return cleanUrl
    }
}
