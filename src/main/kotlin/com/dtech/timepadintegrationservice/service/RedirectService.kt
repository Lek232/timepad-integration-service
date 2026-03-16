package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.component.TimepadClient
import com.dtech.timepadintegrationservice.repository.local.UserDataRepo
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class RedirectService (
    val client: TimepadClient,
    val userDataRepo: UserDataRepo,
){

    fun generateRedirectUrl(eventId: String, userId: Long): String{

        val bookRef = UUID.randomUUID().toString()
        userDataRepo.addBookRef(userId, bookRef)
        val userDataDto = userDataRepo.getUserDataByUserId(userId).toDto()
        val url = client.buildRedirectUrl(eventId, bookRef, userDataDto)
        return url
    }
}