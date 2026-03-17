package com.dtech.timepadintegrationservice.component

import com.dtech.timepadintegrationservice.configuration.QueryParamConfig
import com.dtech.timepadintegrationservice.configuration.RestClientConfig
import com.dtech.timepadintegrationservice.model.dto.event.Event
import com.dtech.timepadintegrationservice.model.dto.eventsList.EventsList
import org.springframework.stereotype.Component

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

    fun approveOrder(eventId: String, orderId: String){
        client.restClient()
            .patch()
            .uri("/v1/events/${eventId}/orders/${orderId}/approve")
            .retrieve()
            .toBodilessEntity()
    }

    fun rejectOrder(eventId: String, orderId: String){
        client.restClient()
            .patch()
            .uri("/v1/events/${eventId}/orders/${orderId}/reject")
            .retrieve()
            .toBodilessEntity()
    }

    fun deleteOrder(eventId: String, orderId: String){
        client.restClient()
            .patch()
            .uri("/v1/events/${eventId}/orders/${orderId}/delete")
            .retrieve()
            .toBodilessEntity()
    }
}