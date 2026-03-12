package com.dtech.timepadintegrationservice.component.exceptions.timepadExceptions

import com.dtech.timepadintegrationservice.model.dto.errors.TimepadErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.client.ClientHttpResponse
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper
import kotlin.time.Duration.Companion.seconds

@Component
class TimepadErrorNormalizer(
    private val objectMapper: ObjectMapper
) {

    fun normalize(response: ClientHttpResponse): TimepadException {
        val httpStatus = HttpStatus.valueOf(response.statusCode.value())
        val body = parseErrorBody(response)

        return when {
            httpStatus.is4xxClientError -> handle4xxError(response, httpStatus, body)
            httpStatus.is5xxServerError -> createUpstreamError(httpStatus, body)
            else -> createUpstreamError(httpStatus, body, "Unexpected HTTP status code")
        }
    }

    private fun handle4xxError(
        response: ClientHttpResponse,
        httpStatus: HttpStatus,
        body: TimepadErrorResponse?
    ): TimepadException {
        return when (httpStatus) {
            HttpStatus.BAD_REQUEST -> createValidationError(body)
            HttpStatus.FORBIDDEN -> createAuthError(body)
            HttpStatus.NOT_FOUND -> createNotFoundError(body)
            HttpStatus.UNPROCESSABLE_CONTENT -> createUnprocessableContentError(body)
            HttpStatus.TOO_MANY_REQUESTS -> createRateLimitedError(response, body)
            else -> createUpstreamError(httpStatus, body, "Client error")
        }
    }

    private fun parseErrorBody(response: ClientHttpResponse): TimepadErrorResponse? {
        return try {
            response.body.let { objectMapper.readValue(it, TimepadErrorResponse::class.java) }
        } catch (_: Exception) {
            null
        }
    }

    private fun createValidationError(body: TimepadErrorResponse?): ValidationError {
        val fieldErrors = body?.responseStatus?.errors?.mapNotNull { error ->
            error.fieldName?.let { fieldName ->
                FieldError(
                    field = fieldName,
                    message = error.message ?: "Validation error",
                    rejectedValue = null
                )
            }
        } ?: emptyList()

        return ValidationError(
            timepadMessage = body?.responseStatus?.message ?: "Validation failed",
            timepadErrorCode = extractErrorCode(body),
            details = extractDetails(body),
            fieldErrors = fieldErrors
        )
    }

    private fun createAuthError(body: TimepadErrorResponse?): AuthError {
        return AuthError(
            timepadMessage = body?.responseStatus?.message ?: "Authentication failed",
            timepadErrorCode = extractErrorCode(body),
            details = extractDetails(body)
        )
    }

    private fun createNotFoundError(body: TimepadErrorResponse?): NotFoundError {
        return NotFoundError(
            timepadMessage = body?.responseStatus?.message ?: "Resource not found",
            timepadErrorCode = extractErrorCode(body),
            details = extractDetails(body)
        )
    }

    private fun createUnprocessableContentError(body: TimepadErrorResponse?): UnprocessableContentError {
        val fieldErrors = body?.responseStatus?.errors?.mapNotNull { error ->
            error.fieldName?.let { fieldName ->
                FieldError(
                    field = fieldName,
                    message = error.message ?: "Unprocessable content error",
                    rejectedValue = null
                )
            }
        } ?: emptyList()

        return UnprocessableContentError(
            timepadMessage = body?.responseStatus?.message ?: "Unprocessable content error",
            timepadErrorCode = extractErrorCode(body),
            details = extractDetails(body),
            fieldErrors = fieldErrors
        )
    }

    private fun createRateLimitedError(
        response: ClientHttpResponse,
        body: TimepadErrorResponse?
    ): RateLimitedError {
        val retryAfter = response.headers.getFirst("Retry-After")?.let {
            try {
                it.toLong().seconds
            } catch (_: NumberFormatException) {
                null
            }
        }

        return RateLimitedError(
            timepadMessage = body?.responseStatus?.message ?: "Rate limit exceeded",
            timepadErrorCode = extractErrorCode(body),
            details = extractDetails(body),
            retryAfter = retryAfter
        )
    }

    private fun createUpstreamError(
        httpStatus: HttpStatus,
        body: TimepadErrorResponse?,
        prefix: String = "Timepad upstream error"
    ): UpstreamError {
        return UpstreamError(
            httpStatus = httpStatus,
            timepadMessage = body?.responseStatus?.message ?: "$prefix: ${httpStatus.value()}",
            timepadErrorCode = extractErrorCode(body),
            details = extractDetails(body)
        )
    }

    private fun extractErrorCode(body: TimepadErrorResponse?): String? {
        return body?.responseStatus?.errorCode
    }

    private fun extractDetails(body: TimepadErrorResponse?): Map<String, Any?> {
        return mapOf(
            "rawResponse" to body,
            "timestamp" to System.currentTimeMillis()
        )
    }
}