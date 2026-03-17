package com.dtech.timepadintegrationservice.component.exceptions.timepadExceptions

import org.springframework.http.HttpMethod
import org.springframework.http.HttpStatusCode
import org.springframework.http.client.ClientHttpResponse
import org.springframework.stereotype.Component
import org.springframework.web.client.DefaultResponseErrorHandler
import java.io.IOException
import java.net.URI

@Component
class TimepadResponseErrorHandler(
    private val errorNormalizer: TimepadErrorNormalizer
) : DefaultResponseErrorHandler() {

    override fun handleError(response: ClientHttpResponse, statusCode: HttpStatusCode, url: URI?, method: HttpMethod?) {
        val exception = errorNormalizer.normalize(response)
        throw exception
    }

    override fun hasError(response: ClientHttpResponse): Boolean {
        return try {
            super.hasError(response)
        } catch (_: IOException) {
            true
        }
    }
}