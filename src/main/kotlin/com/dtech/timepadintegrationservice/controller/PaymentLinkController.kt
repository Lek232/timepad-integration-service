package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.service.controller.PaymentLinkService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.constraints.Positive
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/payment")
@Tag(name = "Payment link", description = "Получение ссылки на оплату")
class PaymentLinkController(
    val paymentLinkService: PaymentLinkService,
) {

    @GetMapping("/{orderId}")
    @Operation(summary = "Получить ссылку")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Не найден заказ или ссылка на оплату"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun getPaymentLink(
        @Parameter(
            description = "ID заказа",
            example = "12345",
            required = true
        )
        @PathVariable
        @Positive(message = "orderId must be positive")
        orderId: Long
    ): ResponseEntity<*> {
        val paymentLink = paymentLinkService.getPaymentLink(orderId)
        return paymentLink.toResponseEntity()
    }
}