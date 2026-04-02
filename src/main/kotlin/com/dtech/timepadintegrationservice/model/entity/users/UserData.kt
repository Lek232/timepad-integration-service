package com.dtech.timepadintegrationservice.model.entity.users

import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import jakarta.persistence.*

@Entity
@Table(name = "users")
data class UserData (

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    @Column(name = "id")
    val userId: Long,
    @Column(name = "first_name")
    val firstName: String,
    @Column(name = "last_name")
    val lastName: String,
    @Column(name = "email", unique = true)
    val email: String,
    @Column(name = "phone")
    val phone: String?,

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
        name = "user_promo_codes",
        joinColumns = [JoinColumn(name = "user_id")],
        indexes = [Index(name = "idx_user_promo_codes_user_id", columnList = "user_id")]
    )
    @Column(name = "promo_code")
    val promoCode: MutableSet<String>?,

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
        name = "user_book_refs",
        joinColumns = [JoinColumn(name = "user_id")],
        indexes = [Index(name = "idx_user_book_refs_user_id", columnList = "user_id")]
    )
    @Column(name = "book_refs")
    val bookRef: MutableSet<String>?
){
    constructor(
        firstName: String,
        lastName: String,
        email: String,
        phone: String? = null
    ) : this(
        userId = 0,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phone = phone,
        promoCode = mutableSetOf(),
        bookRef = mutableSetOf()
    )

    fun toDto(): UserDataDto =
        UserDataDto(
            userId = this.userId,
            firstName = this.firstName,
            lastName = this.lastName,
            email = this.email,
            phone = this.phone,
            promoCodes = this.promoCode?.toList(),
            bookRef = this.bookRef?.toList(),
        )

}