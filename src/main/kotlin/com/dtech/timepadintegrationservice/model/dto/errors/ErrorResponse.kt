package com.dtech.timepadintegrationservice.model.dto.errors

data class ErrorResponse(

    val error: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val path: String? = null
)