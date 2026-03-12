package com.dtech.timepadintegrationservice.component.exceptions.timepadExceptions

import org.springframework.http.client.ClientHttpResponse
import org.springframework.stereotype.Component
import org.springframework.web.client.DefaultResponseErrorHandler
import java.io.IOException

@Component
class TimepadResponseErrorHandler(
    private val errorNormalizer: TimepadErrorNormalizer
) : DefaultResponseErrorHandler() {

    fun handleError(response: ClientHttpResponse) {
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