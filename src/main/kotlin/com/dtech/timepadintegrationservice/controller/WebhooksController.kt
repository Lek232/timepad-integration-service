package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.component.webhooks.WebhookHandling
import com.dtech.timepadintegrationservice.configuration.WebhooksConfig
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.OffsetDateTime


@RestController
@RequestMapping("/api/webhooks")
class WebhooksController(
    val handling: WebhookHandling,
    val webhooksConfig: WebhooksConfig,
) {

    @PostMapping("/order")
    fun handleOrderWebhook(
        @RequestBody payload: String,
        @RequestHeader("X-Hub-Signature") signatureHeader: String?
    ): ResponseEntity<String> {
        val type = "order"
        return handling.webhookHandling(payload, signatureHeader, webhooksConfig.orderSecretPhrase, type)
    }

    @PostMapping("/ticket")
    fun handleTicketWebhook(
        @RequestBody payload: String,
        @RequestHeader("X-Hub-Signature") signatureHeader: String?
    ): ResponseEntity<String> {
        val type = "ticket"
        return handling.webhookHandling(payload, signatureHeader,webhooksConfig.ticketSecretPhrase, type)
    }
}
