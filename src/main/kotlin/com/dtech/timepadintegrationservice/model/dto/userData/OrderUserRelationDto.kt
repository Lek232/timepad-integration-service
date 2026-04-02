package com.dtech.timepadintegrationservice.model.dto.userData

data class OrderUserRelationDto (
    val bookingRef: String,
    val eventId: String,
    val createdAt: String,
    val orderId: String?,
    val orderStatus: String?,
    val paymentLink: String?,
)