package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.component.TimepadClient
import com.dtech.timepadintegrationservice.component.exceptions.exceptionsHandling.OutputExceptionHandler
import com.dtech.timepadintegrationservice.model.dto.order.Order
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/timepad-service-controller/events")
class TimepadController (
    val timepadClient: TimepadClient,
    val handler: OutputExceptionHandler
){

    @GetMapping
    fun getAllEvents(): ResponseEntity<Any> =
        try{
            ResponseEntity.ok(timepadClient.getEventsList())
        } catch(e: Exception){
            handler.handleOutputException(e)
        }

    @GetMapping("/{eventId}")
    fun getEventById(@PathVariable("eventId") eventId: String): ResponseEntity<Any> =
        try{
            ResponseEntity.ok(timepadClient.getEvent(eventId))
        } catch(e: Exception){
            handler.handleOutputException(e)
        }

    @PostMapping("/{eventId}/orders")
    fun postOrder(
        @RequestBody order: Order,
        @PathVariable("eventId") eventId: String
    ): ResponseEntity<Any> =
        try{
            ResponseEntity.ok(timepadClient.postOrder(order, eventId))
        } catch(e: Exception){
            handler.handleOutputException(e)
        }

    @PatchMapping("/{eventId}/orders/{orderId}/approve")
    fun approveOrder(
        @PathVariable("eventId") eventId: String,
        @PathVariable("orderId") orderId: String
    ): ResponseEntity<Any> =
        try{
            ResponseEntity.ok(timepadClient.approveOrder(eventId, orderId))
        } catch(e: Exception){
            handler.handleOutputException(e)
        }

    @PatchMapping("/{eventId}/orders/{orderId}/reject")
    fun rejectOrder(
        @PathVariable("eventId") eventId: String,
        @PathVariable("orderId") orderId: String
    ): ResponseEntity<Any> =
        try{
            ResponseEntity.ok(timepadClient.rejectOrder(eventId, orderId))
        } catch(e: Exception){
            handler.handleOutputException(e)
        }

    @PatchMapping("/{eventId}/orders/{orderId}/delete")
    fun deleteOrder(
        @PathVariable("eventId") eventId: String,
        @PathVariable("orderId") orderId: String
    ): ResponseEntity<Any> =
        try{
            ResponseEntity.ok(timepadClient.deleteOrder(eventId, orderId))
        } catch(e: Exception){
            handler.handleOutputException(e)
        }
}