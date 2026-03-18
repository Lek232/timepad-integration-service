package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.service.RedirectService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/redirect")
class RedirectController(
    val redirect: RedirectService,
) {

    @GetMapping("/event/{eventId}/user/{userId}")
    fun getRedirectUrl(
        @PathVariable("eventId") eventId: Long,
        @PathVariable("userId") userId: Long
    ): ResponseEntity<Map<String, String>>{

       val url = redirect.generateRedirectUrl(eventId, userId)

       return ResponseEntity.ok(mapOf("Link to order tickets to event" to url))
    }
}