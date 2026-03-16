package com.dtech.timepadintegrationservice.model.entity.users

import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import jakarta.persistence.*

@Entity
@Table(name = "users")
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
        joinColumns = [JoinColumn(name = "user_id")]
    )
    @Column(name = "promo_code")
    var promoCode: MutableList<String>? = null,
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "user_book_refs",
        joinColumns = [JoinColumn(name = "user_id")]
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
            promoCodes = this.promoCode,
            bookRef = this.bookRef,
        )

}