package com.dtech.timepadintegrationservice.component.exceptions.timepadExceptions

import org.springframework.http.HttpStatus
import kotlin.time.Duration

sealed class TimepadException(
    open val httpStatus: HttpStatus,
    open val timepadMessage: String,
    open val timepadErrorCode: String? = null,
    open val details: Map<String, Any?> = emptyMap()
) : RuntimeException(timepadMessage)

data class ValidationError(
    override val httpStatus: HttpStatus = HttpStatus.BAD_REQUEST,
    override val timepadMessage: String,
    override val timepadErrorCode: String? = null,
    override val details: Map<String, Any?> = emptyMap(),
    val fieldErrors: List<FieldError> = emptyList()
) : TimepadException(httpStatus, timepadMessage, timepadErrorCode, details)

data class FieldError(
    val field: String,
    val message: String,
    val rejectedValue: Any? = null
)

data class AuthError(
    override val httpStatus: HttpStatus = HttpStatus.FORBIDDEN,
    override val timepadMessage: String,
    override val timepadErrorCode: String? = null,
    override val details: Map<String, Any?> = emptyMap()
) : TimepadException(httpStatus, timepadMessage, timepadErrorCode, details)

data class NotFoundError(
    override val httpStatus: HttpStatus = HttpStatus.NOT_FOUND,
    override val timepadMessage: String,
    override val timepadErrorCode: String? = null,
    override val details: Map<String, Any?> = emptyMap()
) : TimepadException(httpStatus, timepadMessage, timepadErrorCode, details)

data class UnprocessableContentError(
    override val httpStatus: HttpStatus = HttpStatus.UNPROCESSABLE_CONTENT,
    override val timepadMessage: String,
    override val timepadErrorCode: String? = null,
    override val details: Map<String, Any?> = emptyMap(),
    val fieldErrors: List<FieldError> = emptyList()
) : TimepadException(httpStatus, timepadMessage, timepadErrorCode, details)

data class RateLimitedError(
    override val httpStatus: HttpStatus = HttpStatus.TOO_MANY_REQUESTS,
    override val timepadMessage: String,
    override val timepadErrorCode: String? = null,
    override val details: Map<String, Any?> = emptyMap(),
    val retryAfter: Duration? = null
) : TimepadException(httpStatus, timepadMessage, timepadErrorCode, details)

data class UpstreamError(
    override val httpStatus: HttpStatus,
    override val timepadMessage: String,
    override val timepadErrorCode: String? = null,
    override val details: Map<String, Any?> = emptyMap()
) : TimepadException(httpStatus, timepadMessage, timepadErrorCode, details)