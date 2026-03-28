package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.users.UserData
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserDataRepo : JpaRepository <UserData, Long> {

    fun getUserDataByUserId(userId: Long): UserData?

    fun findByUserId(userId: Long): UserData?
}