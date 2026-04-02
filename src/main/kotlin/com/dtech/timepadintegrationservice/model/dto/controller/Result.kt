package com.dtech.timepadintegrationservice.model.dto.controller

import com.dtech.timepadintegrationservice.model.dto.errors.ErrorResponse
import org.springframework.http.ResponseEntity

sealed class Result<out T> {

    data class Success<T>(val data: T) : Result<T>()

    data class Error(val errorResponse: ErrorResponse) : Result<Nothing>()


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