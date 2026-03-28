package com.dtech.timepadintegrationservice.model.dto.errors

data class OutputErrorResponse(

    val error: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val path: String? = null
)