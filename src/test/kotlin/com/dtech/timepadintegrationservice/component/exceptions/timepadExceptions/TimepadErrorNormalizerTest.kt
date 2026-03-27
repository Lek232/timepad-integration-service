package com.dtech.timepadintegrationservice.component.exceptions.timepadExceptions

import com.dtech.timepadintegrationservice.model.dto.errors.TimepadErrorResponse
import com.dtech.timepadintegrationservice.model.dto.errors.TimepadResponseStatus
import com.dtech.timepadintegrationservice.model.dto.errors.TimepadErrorDetail
import io.mockk.mockk
import io.mockk.every
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.http.client.ClientHttpResponse
import tools.jackson.databind.ObjectMapper
import java.io.ByteArrayInputStream

class TimepadErrorNormalizerTest {

    private lateinit var normalizer: TimepadErrorNormalizer
    private lateinit var objectMapper: ObjectMapper

    @BeforeEach
    fun setUp() {
        objectMapper = ObjectMapper()
        normalizer = TimepadErrorNormalizer(objectMapper)
    }

    @Test
    fun `should return ValidationError for BAD_REQUEST with field errors`() {

        val errorBody = TimepadErrorResponse(
            responseStatus = TimepadResponseStatus(
                message = "Validation failed",
                errorCode = "ErrorCode",
                errors = listOf(
                    TimepadErrorDetail(
                        fieldName = "fieldOne",
                        message = "Invalid fieldOne"
                    ),
                    TimepadErrorDetail(
                        fieldName = "fieldTwo",
                        message = "Invalid fieldTwo"
                    )
                )
            )
        )
        val bodyJson = objectMapper.writeValueAsString(errorBody)

        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.BAD_REQUEST.value())
        every { response.body } returns ByteArrayInputStream(bodyJson.toByteArray())

        val exception = normalizer.normalize(response)

        assertTrue(exception is ValidationError)
        val validationError = exception as ValidationError
        assertEquals("Validation failed", validationError.timepadMessage)
        assertEquals("ErrorCode", validationError.timepadErrorCode)
        assertEquals(2, validationError.fieldErrors.size)
        assertEquals("fieldOne", validationError.fieldErrors[0].field)
        assertEquals("Invalid fieldOne", validationError.fieldErrors[0].message)
        assertEquals("fieldTwo", validationError.fieldErrors[1].field)
        assertEquals("Invalid fieldTwo", validationError.fieldErrors[1].message)
    }

    @Test
    fun `should return ValidationError with default message when body is empty`() {
        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.BAD_REQUEST.value())
        every { response.body } returns ByteArrayInputStream(ByteArray(0))

        val exception = normalizer.normalize(response)

        assertTrue(exception is ValidationError)
        val validationError = exception as ValidationError
        assertEquals("Validation failed", validationError.timepadMessage)
        assertTrue(validationError.fieldErrors.isEmpty())
    }

    @Test
    fun `should return AuthError for FORBIDDEN`() {
        val errorBody = TimepadErrorResponse(
            responseStatus = TimepadResponseStatus(
                message = "Invalid API token",
                errorCode = "FORBIDDEN"
            )
        )
        val bodyJson = objectMapper.writeValueAsString(errorBody)

        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.FORBIDDEN.value())
        every { response.body } returns ByteArrayInputStream(bodyJson.toByteArray())

        val exception = normalizer.normalize(response)

        assertTrue(exception is AuthError)
        val authError = exception as AuthError
        assertEquals("Invalid API token", authError.timepadMessage)
        assertEquals("FORBIDDEN", authError.timepadErrorCode)
        assertEquals(HttpStatus.FORBIDDEN, authError.httpStatus)
    }

    @Test
    fun `should return AuthError with default message when body is empty`() {
        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.FORBIDDEN.value())
        every { response.body } returns ByteArrayInputStream(ByteArray(0))

        val exception = normalizer.normalize(response)

        assertTrue(exception is AuthError)
        val authError = exception as AuthError
        assertEquals("Authentication failed", authError.timepadMessage)
    }

    @Test
    fun `should return NotFoundError for NOT_FOUND`() {
        val errorBody = TimepadErrorResponse(
            responseStatus = TimepadResponseStatus(
                message = "Event not found",
                errorCode = "NOT_FOUND"
            )
        )
        val bodyJson = objectMapper.writeValueAsString(errorBody)

        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.NOT_FOUND.value())
        every { response.body } returns ByteArrayInputStream(bodyJson.toByteArray())

        val exception = normalizer.normalize(response)

        assertTrue(exception is NotFoundError)
        val notFoundError = exception as NotFoundError
        assertEquals("Event not found", notFoundError.timepadMessage)
        assertEquals("NOT_FOUND", notFoundError.timepadErrorCode)
        assertEquals(HttpStatus.NOT_FOUND, notFoundError.httpStatus)
    }

    @Test
    fun `should return UnprocessableContentError for UNPROCESSABLE_CONTENT`() {
        val errorBody = TimepadErrorResponse(
            responseStatus = TimepadResponseStatus(
                message = "Cannot process request",
                errorCode = "UNPROCESSABLE_CONTENT",
                errors = listOf(
                    TimepadErrorDetail(
                        fieldName = "field",
                        message = "Invalid field"
                    )
                )
            )
        )
        val bodyJson = objectMapper.writeValueAsString(errorBody)

        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.UNPROCESSABLE_CONTENT.value())
        every { response.body } returns ByteArrayInputStream(bodyJson.toByteArray())

        val exception = normalizer.normalize(response)

        assertTrue(exception is UnprocessableContentError)
        val unprocessableError = exception as UnprocessableContentError
        assertEquals("Cannot process request", unprocessableError.timepadMessage)
        assertEquals("UNPROCESSABLE_CONTENT", unprocessableError.timepadErrorCode)
        assertEquals(1, unprocessableError.fieldErrors.size)
        assertEquals("field", unprocessableError.fieldErrors[0].field)
    }

    @Test
    fun `should return RateLimitedError with retry-after header`() {
        val errorBody = TimepadErrorResponse(
            responseStatus = TimepadResponseStatus(
                message = "Too many requests",
                errorCode = "TOO_MANY_REQUESTS"
            )
        )
        val bodyJson = objectMapper.writeValueAsString(errorBody)

        val headers = HttpHeaders()
        headers.add("Retry-After", "60")

        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.TOO_MANY_REQUESTS.value())
        every { response.body } returns ByteArrayInputStream(bodyJson.toByteArray())
        every { response.headers } returns headers

        val exception = normalizer.normalize(response)

        assertTrue(exception is RateLimitedError)
        val rateLimitedError = exception as RateLimitedError
        assertEquals("Too many requests", rateLimitedError.timepadMessage)
        assertEquals("TOO_MANY_REQUESTS", rateLimitedError.timepadErrorCode)
        assertNotNull(rateLimitedError.retryAfter)
        assertEquals(60, rateLimitedError.retryAfter?.inWholeSeconds)
    }

    @Test
    fun `should return RateLimitedError without retry-after when header missing`() {
        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.TOO_MANY_REQUESTS.value())
        every { response.body } returns ByteArrayInputStream(ByteArray(0))
        every { response.headers } returns HttpHeaders()

        val exception = normalizer.normalize(response)

        assertTrue(exception is RateLimitedError)
        val rateLimitedError = exception as RateLimitedError
        assertEquals("Rate limit exceeded", rateLimitedError.timepadMessage)
        assertNull(rateLimitedError.retryAfter)
    }

    @Test
    fun `should return UpstreamError for 5xx server error`() {
        val errorBody = TimepadErrorResponse(
            responseStatus = TimepadResponseStatus(
                message = "Internal server error",
                errorCode = "INTERNAL_SERVER_ERROR"
            )
        )
        val bodyJson = objectMapper.writeValueAsString(errorBody)

        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value())
        every { response.body } returns ByteArrayInputStream(bodyJson.toByteArray())

        val exception = normalizer.normalize(response)

        assertTrue(exception is UpstreamError)
        val upstreamError = exception as UpstreamError
        assertEquals("Internal server error", upstreamError.timepadMessage)
        assertEquals("INTERNAL_SERVER_ERROR", upstreamError.timepadErrorCode)
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, upstreamError.httpStatus)
    }

    @Test
    fun `should return UpstreamError with default message for unknown 4xx error`() {
        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.CONFLICT.value())
        every { response.body } returns ByteArrayInputStream(ByteArray(0))

        val exception = normalizer.normalize(response)

        assertTrue(exception is UpstreamError)
        val upstreamError = exception as UpstreamError
        assertEquals("Client error: 409", upstreamError.timepadMessage)
        assertEquals(HttpStatus.CONFLICT, upstreamError.httpStatus)
    }

    @Test
    fun `should include timestamp in details`() {
        val response = mockk<ClientHttpResponse>()
        every { response.statusCode } returns HttpStatusCode.valueOf(HttpStatus.BAD_REQUEST.value())
        every { response.body } returns ByteArrayInputStream(ByteArray(0))

        val exception = normalizer.normalize(response)

        assertTrue(exception is ValidationError)
        val details = exception.details
        assertTrue(details.containsKey("timestamp"))
        assertTrue(details["timestamp"] is Long)
    }
}