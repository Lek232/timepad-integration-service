package com.dtech.timepadintegrationservice.component.exceptions.outputExceptions

import com.dtech.timepadintegrationservice.model.dto.errors.ErrorType
import com.dtech.timepadintegrationservice.model.dto.timepadClient.TimepadResult
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException
import java.net.ConnectException
import java.net.SocketTimeoutException


@Component
class OutputExceptionHandler {

    fun handleOutputException(e: Exception): TimepadResult.Error =
        when (e) {
            is HttpClientErrorException -> handleHttpClientException(e)
            is ConnectException -> createErrorResult(
                ErrorType.SERVICE_UNAVAILABLE,
                HttpStatus.SERVICE_UNAVAILABLE
            )
            is SocketTimeoutException -> createErrorResult(
                ErrorType.TIMEOUT,
                HttpStatus.GATEWAY_TIMEOUT
            )
            else -> createErrorResult(
                ErrorType.INTERNAL_ERROR,
                HttpStatus.INTERNAL_SERVER_ERROR,
                e.message
            )
        }

    fun createErrorResult(
        errorType: ErrorType,
        status: HttpStatusCode,
        additionalMessage: String? = null
    ): TimepadResult.Error {
        val errorResponse = errorType.createResponse(additionalMessage)
        return TimepadResult.Error(errorResponse)
    }

    private fun handleHttpClientException(ex: HttpClientErrorException): TimepadResult.Error {
        val errorType = when (ex.statusCode) {
            HttpStatus.NOT_FOUND -> ErrorType.NOT_FOUND
            HttpStatus.BAD_REQUEST -> ErrorType.BAD_REQUEST
            else -> ErrorType.INTERNAL_ERROR
        }
        return createErrorResult(
            errorType,
            ex.statusCode,
            ex.responseBodyAsString
        )
    }
}
