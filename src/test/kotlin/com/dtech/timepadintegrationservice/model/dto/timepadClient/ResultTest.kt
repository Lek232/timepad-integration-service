package com.dtech.timepadintegrationservice.model.dto.timepadClient

import com.dtech.timepadintegrationservice.model.dto.controller.Result
import com.dtech.timepadintegrationservice.model.dto.errors.ErrorResponse
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.http.HttpStatus

class ResultTest {

    @Test
    fun `toResponseEntity should return OK with data for Success`() {

        val data = "test data"
        val result = Result.Success(data)

        val response = result.toResponseEntity()

        assertEquals(HttpStatus.OK, response.statusCode)
        assertEquals(data, response.body)
    }

    @Test
    fun `toResponseEntity should return error status with error response for Error`() {

        val errorResponse = ErrorResponse(
            error = "404",
            message = "Not found"
        )
        val result = Result.Error(errorResponse)

        val response = result.toResponseEntity()

        assertEquals(HttpStatus.NOT_FOUND, response.statusCode)
        assertEquals(errorResponse, response.body)
    }

    @Test
    fun `toResponseEntity should handle invalid error code`() {

        val errorResponse = ErrorResponse(
            error = "invalid",
            message = "Some error"
        )
        val result = Result.Error(errorResponse)

        val response = result.toResponseEntity()

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.statusCode)
        assertEquals(errorResponse, response.body)
    }
}