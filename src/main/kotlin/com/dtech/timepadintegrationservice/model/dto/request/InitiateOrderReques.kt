package com.dtech.timepadintegrationservice.model.dto.request

data class InitiateOrderRequest(
    val eventId: Long,
    val userId: Long
)