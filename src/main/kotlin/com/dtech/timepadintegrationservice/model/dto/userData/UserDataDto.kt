package com.dtech.timepadintegrationservice.model.dto.userData

data class UserDataDto(
    val userId: Long? = null,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String? = null,
    val promoCodes: List<String>? = null,
    val bookRef: List<String>? = null,
)