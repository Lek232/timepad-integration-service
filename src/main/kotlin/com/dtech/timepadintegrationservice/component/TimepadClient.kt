package com.dtech.timepadintegrationservice.component

import com.dtech.timepadintegrationservice.component.exceptions.outputExceptions.OutputExceptionHandler
import com.dtech.timepadintegrationservice.configuration.QueryParamConfig
import com.dtech.timepadintegrationservice.configuration.RestClientConfig
import com.dtech.timepadintegrationservice.model.dto.controller.Result
import com.dtech.timepadintegrationservice.model.dto.timepadClient.event.Event
import com.dtech.timepadintegrationservice.model.dto.timepadClient.eventsList.EventsList
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException

@Component
class TimepadClient(
    val client: RestClientConfig,
    val queryParam: QueryParamConfig,
    val handler: OutputExceptionHandler,
) {

    fun getEventsList(): Result<EventsList>  =
        try {
            Result.Success(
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
                    ?: EventsList(0, emptyList())
            )
        } catch (e: Exception){
            handler.handleOutputException(e)
        }

    fun getEvent(eventId: Long): Result<Event> =
        try {
            Result.Success(
                client.restClient()
                .get()
                .uri("/v1/events/${eventId}")
                .retrieve()
                .body(Event::class.java)
                ?: throw HttpClientErrorException.create(
                    HttpStatus.NOT_FOUND,
                    "Event not found",
                    HttpHeaders(),
                    "Event not found".toByteArray(),
                    Charsets.UTF_8
                )
            )
        } catch (e: Exception) {
            handler.handleOutputException(e)
        }

    fun approveOrder(eventId: Long, orderId: Long): Result<ResponseEntity<Void>> {
        return try {
            Result.Success(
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

    fun rejectOrder(eventId: Long, orderId: Long): Result<ResponseEntity<Void>> {
        return try {
            Result.Success(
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

    fun deleteOrder(eventId: Long, orderId: Long): Result<ResponseEntity<Void>> {
        return try {
            Result.Success(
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