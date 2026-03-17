package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.users.UserData
import jakarta.transaction.Transactional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface UserDataRepo : JpaRepository <UserData, Long> {

    fun getUserDataByUserId(userId: Long): UserData?

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO user_book_refs (user_id, book_refs) VALUES (:userId, :bookRef)", nativeQuery = true)
    fun addBookRef(@Param("userId") userId: Long, @Param("bookRef") bookRef: String)

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO user_promo_codes (user_id, promo_code) VALUES (:userId, :promoCode)", nativeQuery = true)
    fun addPromoCode(@Param("userId") userId: Long, @Param("promoCode") promoCode: String)
}