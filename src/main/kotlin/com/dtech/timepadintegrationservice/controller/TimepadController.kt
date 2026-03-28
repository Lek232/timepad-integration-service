package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.component.TimepadClient
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/events")
class TimepadController(
    private val timepadClient: TimepadClient,
) {

    @GetMapping
    fun getAllEvents(): ResponseEntity<*> =
        timepadClient.getEventsList().toResponseEntity()

    @GetMapping("/{eventId}")
    fun getEventById(@PathVariable eventId: Long): ResponseEntity<*> =
        timepadClient.getEvent(eventId).toResponseEntity()

    @PatchMapping("/{eventId}/orders/{orderId}/approve")
    fun approveOrder(
        @PathVariable eventId: Long,
        @PathVariable orderId: Long
    ): ResponseEntity<*> =
        timepadClient.approveOrder(eventId, orderId).toResponseEntity()

    @PatchMapping("/{eventId}/orders/{orderId}/reject")
    fun rejectOrder(
        @PathVariable eventId: Long,
        @PathVariable orderId: Long
    ): ResponseEntity<*> =
        timepadClient.rejectOrder(eventId, orderId).toResponseEntity()

    @PatchMapping("/{eventId}/orders/{orderId}/delete")
    fun deleteOrder(
        @PathVariable eventId: Long,
        @PathVariable orderId: Long
    ): ResponseEntity<*> =
        timepadClient.deleteOrder(eventId, orderId).toResponseEntity()
}