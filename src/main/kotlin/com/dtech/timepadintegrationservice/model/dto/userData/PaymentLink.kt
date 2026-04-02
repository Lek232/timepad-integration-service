package com.dtech.timepadintegrationservice.model.dto.userData

data class PaymentLink (
    val paymentLink: String,
    val orderId: String,
    val status: String
)