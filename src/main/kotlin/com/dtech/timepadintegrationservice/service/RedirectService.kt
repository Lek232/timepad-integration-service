package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.component.TimepadClient
import com.dtech.timepadintegrationservice.model.entity.users.UserOrderRelationEntity
import com.dtech.timepadintegrationservice.repository.local.UserDataRepo
import com.dtech.timepadintegrationservice.repository.local.UserOrderRelationRepo
import org.springframework.stereotype.Service
import org.springframework.web.util.UriComponentsBuilder
import java.util.UUID

@Service
class RedirectService (
    val client: TimepadClient,
    val userDataRepo: UserDataRepo,
    val userOrderRelationRepo: UserOrderRelationRepo,
){

    fun generateRedirectUrl(eventId: Long, userId: Long): String{

        val event = client.getEvent(eventId).getOrNull()
            ?: throw RuntimeException("Event $eventId not found")

        val eventUrl = event.url
        val bookRef = UUID.randomUUID().toString()
        val userDataDto = userDataRepo.getUserDataByUserId(userId)?.toDto()
            ?: return  eventUrl

        val relation = UserOrderRelationEntity(
            bookingRef = bookRef,
            userId = userId,
            eventId = eventId,
        )
        userOrderRelationRepo.save(relation)

        val url = UriComponentsBuilder.fromUriString(eventUrl)
            .queryParam("twf_prefill_attendees[0][name]", userDataDto.firstName)
            .queryParam("twf_prefill_attendees[0][surname]", userDataDto.lastName)
            .queryParam("twf_prefill_attendees[0][mail]", userDataDto.email)
            .queryParam("twf_prefill_aux[booking_ref]", bookRef)
            .queryParam("twf_prefill_aux[user_id]", userDataDto.userId)
            .apply {
                userDataDto.phone?.let {
                    queryParam("twf_prefill_attendees[0][phone]", it)
                }
                userDataDto.promoCodes?.forEachIndexed { index, code ->
                    queryParam("twf_prefill_promocodes[$index]", code)
                }
            }
            .build()
            .toUriString()

        userDataRepo.addBookRef(userId, bookRef)

        return url
    }
}