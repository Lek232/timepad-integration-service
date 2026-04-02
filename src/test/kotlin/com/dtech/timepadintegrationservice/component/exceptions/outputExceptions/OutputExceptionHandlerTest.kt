package com.dtech.timepadintegrationservice.component.exceptions.outputExceptions

import com.dtech.timepadintegrationservice.model.dto.errors.ErrorType
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.web.client.HttpClientErrorException
import java.net.ConnectException
import java.net.SocketTimeoutException


class OutputExceptionHandlerTest {

    private lateinit var handler: OutputExceptionHandler

    @BeforeEach
    fun setUp() {
        handler = OutputExceptionHandler()
    }

    @Test
    fun `handleOutputException should handle HttpClientErrorException with NOT_FOUND`() {
        
        val exception = mockk<HttpClientErrorException>()
        every { exception.statusCode } returns HttpStatus.NOT_FOUND
        every { exception.responseBodyAsString } returns "Event not found"

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("404", error.error)
        assertEquals("Event not found", error.message)
        assertTrue(error.timestamp > 0)
    }

    @Test
    fun `handleOutputException should handle DataIntegrityViolationException with CONFLICT`() {

        val exception = DataIntegrityViolationException("Дублирование данных")

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("409", error.error)
        assertEquals("Дублирование данных", error.message)
        assertTrue(error.timestamp > 0)
    }

    @Test
    fun `handleOutputException should handle HttpClientErrorException with BAD_REQUEST`() {
        
        val exception = mockk<HttpClientErrorException>()
        every { exception.statusCode } returns HttpStatus.BAD_REQUEST
        every { exception.responseBodyAsString } returns "Invalid request parameters"

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("400", error.error)
        assertEquals("Invalid request parameters", error.message)
    }

    @Test
    fun `handleOutputException should handle HttpClientErrorException with FORBIDDEN`() {
        
        val exception = mockk<HttpClientErrorException>()
        every { exception.statusCode } returns HttpStatus.FORBIDDEN
        every { exception.responseBodyAsString } returns "Access denied"

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("403", error.error)
        assertEquals("Access denied", error.message)
    }

    @Test
    fun `handleOutputException should handle ConnectException`() {
        
        val exception = ConnectException("Connection refused")

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("503", error.error)
        assertEquals(ErrorType.SERVICE_UNAVAILABLE.defaultMessage, error.message)
    }

    @Test
    fun `handleOutputException should handle SocketTimeoutException`() {
        
        val exception = SocketTimeoutException("Read timed out")

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("504", error.error)
        assertEquals(ErrorType.TIMEOUT.defaultMessage, error.message)
    }

    @Test
    fun `handleOutputException should handle generic Exception`() {
        
        val exception = RuntimeException("Unexpected error occurred")

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("500", error.error)
        assertEquals("Unexpected error occurred", error.message)
    }

    @Test
    fun `handleOutputException should handle generic Exception without message`() {
        
        val exception = RuntimeException()

        val result = handler.handleOutputException(exception)

        val error = result.errorResponse
        assertEquals("500", error.error)
        assertEquals(ErrorType.INTERNAL_ERROR.defaultMessage, error.message)
    }

    @Test
    fun `createErrorResponse should create correct error response`() {
        
        val errorType = ErrorType.NOT_FOUND
        val status = HttpStatus.NOT_FOUND
        val additionalMessage = "Custom error message"

        val result = handler.createErrorResult(errorType, status, additionalMessage)

        val error = result.errorResponse
        assertEquals("404", error.error)
        assertEquals("Custom error message", error.message)
        assertTrue(error.timestamp > 0)
    }

    @Test
    fun `createErrorResponse should use default message when additionalMessage is null`() {
        
        val errorType = ErrorType.SERVICE_UNAVAILABLE
        val status = HttpStatus.SERVICE_UNAVAILABLE

        val result = handler.createErrorResult(errorType, status, null)

        val error = result.errorResponse
        assertEquals("503", error.error)
        assertEquals(ErrorType.SERVICE_UNAVAILABLE.defaultMessage, error.message)
    }
}