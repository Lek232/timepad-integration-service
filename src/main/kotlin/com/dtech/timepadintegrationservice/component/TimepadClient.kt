package com.dtech.timepadintegrationservice.component

import com.dtech.timepadintegrationservice.component.exceptions.outputExceptions.OutputExceptionHandler
import com.dtech.timepadintegrationservice.configuration.QueryParamConfig
import com.dtech.timepadintegrationservice.configuration.RestClientConfig
import com.dtech.timepadintegrationservice.model.dto.timepadClient.TimepadResult
import com.dtech.timepadintegrationservice.model.dto.timepadClient.event.Event
import com.dtech.timepadintegrationservice.model.dto.timepadClient.eventsList.EventsList
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component

@Component
class TimepadClient(
    val client: RestClientConfig,
    val queryParam: QueryParamConfig,
    val handler: OutputExceptionHandler,
) {

    fun getEventsList(): TimepadResult<EventsList>  =
        try {
            TimepadResult.Success(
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
            )
        } catch (e: Exception){
            handler.handleOutputException(e)
        }

    fun getEvent(eventId: Long): TimepadResult<Event> =
        try {
            TimepadResult.Success(
                client.restClient()
                .get()
                .uri("/v1/events/${eventId}")
                .retrieve()
                .body(Event::class.java)
                ?: Event()
            )
        } catch (e: Exception) {
            handler.handleOutputException(e)
        }

    fun approveOrder(eventId: Long, orderId: Long): TimepadResult<ResponseEntity<Void>> {
        return try {
            TimepadResult.Success(
                client.restClient()
                    .patch()
                    .uri("/v1/events/${eventId}/orders/${orderId}/approve")
                    .retrieve()
                    .toBodilessEntity()
            )
        } catch (e: Exception) {
            handler.handleOutputException(e)
        }
    }

    fun rejectOrder(eventId: Long, orderId: Long): TimepadResult<ResponseEntity<Void>> {
        return try {
            TimepadResult.Success(
                client.restClient()
                    .patch()
                    .uri("/v1/events/${eventId}/orders/${orderId}/reject")
                    .retrieve()
                    .toBodilessEntity()
            )
        } catch (e: Exception) {
            handler.handleOutputException(e)
        }
    }

    fun deleteOrder(eventId: Long, orderId: Long): TimepadResult<ResponseEntity<Void>> {
        return try {
            TimepadResult.Success(
                client.restClient()
                    .patch()
                    .uri("/v1/events/${eventId}/orders/${orderId}/delete")
                    .retrieve()
                    .toBodilessEntity()
            )
        } catch (e: Exception) {
            handler.handleOutputException(e)
        }
    }
}