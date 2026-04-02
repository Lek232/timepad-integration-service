package com.dtech.timepadintegrationservice.component.exceptions.outputExceptions

import com.dtech.timepadintegrationservice.model.dto.errors.ErrorType
import com.dtech.timepadintegrationservice.model.dto.controller.Result
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException
import java.net.ConnectException
import java.net.SocketTimeoutException


@Component
class OutputExceptionHandler {

    fun handleOutputException(e: Exception): Result.Error =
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
            is DataIntegrityViolationException -> createErrorResult(
                ErrorType.CONFLICT,
                HttpStatus.CONFLICT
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
    ): Result.Error {
        val errorResponse = errorType.createResponse(additionalMessage)
        return Result.Error(errorResponse)
    }

    private fun handleHttpClientException(ex: HttpClientErrorException): Result.Error {
        val errorType = when (ex.statusCode) {
            HttpStatus.FORBIDDEN -> ErrorType.FORBIDDEN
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
