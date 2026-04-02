package com.dtech.timepadintegrationservice.model.dto.userData

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserDataDto(

    val userId: Long? = null,

    @field:NotBlank(message = "firstName is required")
    val firstName: String,

    @field:NotBlank(message = "lastName is required")
    val lastName: String,

    @field:NotBlank(message = "email is required")
    @field:Email(message = "email should be valid")
    val email: String,

    val phone: String? = null,
    val promoCodes: List<String>? = null,
    val bookRef: List<String>? = null,
)