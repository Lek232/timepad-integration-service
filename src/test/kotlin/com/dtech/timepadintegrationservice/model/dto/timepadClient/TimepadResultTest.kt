package com.dtech.timepadintegrationservice.model.dto.timepadClient

import com.dtech.timepadintegrationservice.model.dto.errors.OutputErrorResponse
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.http.HttpStatus

class TimepadResultTest {

    @Test
    fun `toResponseEntity should return OK with data for Success`() {

        val data = "test data"
        val result = TimepadResult.Success(data)

        val response = result.toResponseEntity()

        assertEquals(HttpStatus.OK, response.statusCode)
        assertEquals(data, response.body)
    }

    @Test
    fun `toResponseEntity should return error status with error response for Error`() {

        val errorResponse = OutputErrorResponse(
            error = "404",
            message = "Not found"
        )
        val result = TimepadResult.Error(errorResponse)

        val response = result.toResponseEntity()

        assertEquals(HttpStatus.NOT_FOUND, response.statusCode)
        assertEquals(errorResponse, response.body)
    }

    @Test
    fun `toResponseEntity should handle invalid error code`() {

        val errorResponse = OutputErrorResponse(
            error = "invalid",
            message = "Some error"
        )
        val result = TimepadResult.Error(errorResponse)

        val response = result.toResponseEntity()

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.statusCode)
        assertEquals(errorResponse, response.body)
    }
}