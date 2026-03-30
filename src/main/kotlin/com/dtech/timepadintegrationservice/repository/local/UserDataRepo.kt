package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.users.UserData
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserDataRepo : JpaRepository <UserData, Long> {

    @EntityGraph(attributePaths = ["promoCode", "bookRef"])
    fun getUserDataByUserId(userId: Long): UserData?

    @EntityGraph(attributePaths = ["promoCode", "bookRef"])
    fun findByUserId(userId: Long): UserData?

    @EntityGraph(attributePaths = ["promoCode", "bookRef"])
    override fun findAll(): List<UserData>
}