package com.dtech.timepadintegrationservice.model.dto.userData

data class UserDataDto(
    val userId: Long = 0,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String? = null,
    val promoCodes: MutableList<String>? = null,
    val bookRef: MutableList<String>? = null,
)