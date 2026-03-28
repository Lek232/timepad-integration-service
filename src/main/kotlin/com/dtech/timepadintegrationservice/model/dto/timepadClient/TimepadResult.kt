package com.dtech.timepadintegrationservice.model.dto.timepadClient

import com.dtech.timepadintegrationservice.model.dto.errors.OutputErrorResponse
import org.springframework.http.ResponseEntity

sealed class TimepadResult<out T> {

    data class Success<T>(val data: T) : TimepadResult<T>()

    data class Error(val errorResponse: OutputErrorResponse) : TimepadResult<Nothing>()


    fun toResponseEntity(): ResponseEntity<*> {
        return when (this) {
            is Success -> ResponseEntity.ok(data)
            is Error -> ResponseEntity
                .status(errorResponse.error.toIntOrNull() ?: 500)
                .body(errorResponse)
        }
    }

    fun getOrNull(): T? = if (this is Success) data else null
}