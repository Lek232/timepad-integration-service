package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.users.UserOrderRelationEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserOrderRelationRepo : JpaRepository<UserOrderRelationEntity, Long> {

    fun findFirstByBookingRef(bookingRef: String): UserOrderRelationEntity?

    fun findAllByUserId(userId: Long): List<UserOrderRelationEntity>
}