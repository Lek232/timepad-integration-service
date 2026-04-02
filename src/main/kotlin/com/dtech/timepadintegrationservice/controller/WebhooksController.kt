package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.component.webhooks.WebhookHandling
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/webhooks")
@Tag(name = "Контроллер вебхуков", description = "Контроллер, который принимает вебхуки")
class WebhooksController(
    val handling: WebhookHandling,
) {

    @PostMapping("/order")
    @Operation(summary = "Прием вебхука", description = "Прием вебхука и ответ отправившему сервису")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Webhook accepted and processing"),
            ApiResponse(responseCode = "403", description = "Invalid signature"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),

        ]
    )
    fun handleOrderWebhook(
        @RequestBody payload: String,
        @RequestHeader("X-Hub-Signature") signatureHeader: String?
    ): ResponseEntity<String> {
        val type = "order"
        return handling.webhookHandling(payload, signatureHeader,  type)
    }
}
