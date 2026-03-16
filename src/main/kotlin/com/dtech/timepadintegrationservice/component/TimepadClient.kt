package com.dtech.timepadintegrationservice.component

import com.dtech.timepadintegrationservice.configuration.QueryParamConfig
import com.dtech.timepadintegrationservice.configuration.RestClientConfig
import com.dtech.timepadintegrationservice.model.dto.event.Event
import com.dtech.timepadintegrationservice.model.dto.eventsList.EventsList
import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import org.springframework.stereotype.Component
import org.springframework.web.util.UriComponentsBuilder

@Component
class TimepadClient(
    val client: RestClientConfig,
    val queryParam: QueryParamConfig,
) {

    fun getEventsList(): EventsList =
        client.restClient()
            .get()
            .uri { uriBuilder ->
                uriBuilder.path("/v1/events")
                    .queryParam("organization_ids", queryParam.organizationId)
                    .queryParam("limit", queryParam.limit)
                    .queryParam("skip", queryParam.skip)
                    .queryParam("access_statuses", *queryParam.eventAccessStatus.toTypedArray())
                    .queryParam("moderation_statuses", *queryParam.eventModerationStatus.toTypedArray())
                    .build()
            }
            .retrieve()
            .body(EventsList::class.java)
            ?: EventsList()

    fun getEvent(eventId: String): Event =
        client.restClient()
            .get()
            .uri("/v1/events/${eventId}")
            .retrieve()
            .body(Event::class.java)
            ?: Event()

    fun getEventUrl(eventId: String): String {
        val event = getEvent(eventId)
        return event.url
    }

    fun buildRedirectUrl(
        eventId: String,
        bookRef: String,
        userData: UserDataDto
    ): String {
        val eventUrl = getEventUrl(eventId)

        return UriComponentsBuilder.fromUriString(eventUrl)
            .queryParam("twf_prefill_attendees[0][name]", userData.firstName)
            .queryParam("twf_prefill_attendees[0][surname]", userData.lastName)
            .queryParam("twf_prefill_attendees[0][mail]", userData.email)
            .queryParam("twf_prefill_aux[booking_ref]", bookRef)
            .queryParam("twf_prefill_aux[user_id]", userData.userId)
            .apply {
                userData.phone?.let {
                    queryParam("twf_prefill_attendees[0][phone]", it)
                }
                userData.promoCodes?.forEachIndexed { index, code ->
                    queryParam("twf_prefill_promocodes[$index]", code)
                }
            }
            .build()
            .toUriString()
    }

    fun approveOrder(eventId: String, orderId: String){
        client.restClient()
            .patch()
            .uri("/v1/events/${eventId}/orders/${orderId}/approve")
    }

    fun rejectOrder(eventId: String, orderId: String){
        client.restClient()
            .patch()
            .uri("/v1/events/${eventId}/orders/${orderId}/reject")
    }

    fun deleteOrder(eventId: String, orderId: String){
        client.restClient()
            .patch()
            .uri("/v1/events/${eventId}/orders/${orderId}/delete")
    }
}