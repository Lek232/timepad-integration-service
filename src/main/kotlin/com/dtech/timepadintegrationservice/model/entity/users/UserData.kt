package com.dtech.timepadintegrationservice.model.entity.users

import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import jakarta.persistence.*

@Entity
@Table(name = "users", indexes = [
    Index(name = "idx_users_user_id", columnList = "id"),
    Index(name = "idx_local_orders_booking_ref", columnList = "booking_ref"),
])
class UserData (

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    @Column(name = "id")
    var userId: Long = 0,
    @Column(name = "first_name")
    var firstName: String,
    @Column(name = "last_name")
    var lastName: String,
    @Column(name = "email")
    var email: String,
    @Column(name = "phone")
    var phone: String? = null,
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "user_promo_codes",
        joinColumns = [JoinColumn(name = "user_id")],
        indexes = [Index(name = "idx_user_promo_codes_user_id", columnList = "user_id")]
    )
    @Column(name = "promo_code")
    var promoCode: MutableList<String>? = null,
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "user_book_refs",
        joinColumns = [JoinColumn(name = "user_id")],
        indexes = [Index(name = "idx_user_book_refs_user_id", columnList = "user_id")]
    )
    @Column(name = "book_refs")
    var bookRef: MutableList<String>? = null
){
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