package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.model.dto.request.InitiateOrderRequest
import com.dtech.timepadintegrationservice.service.controller.OrderManageService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.constraints.Positive
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order Manage", description = "Создание и просмотр заказов")
class OrderManageController(
    val orderManageService: OrderManageService,
) {

    @PostMapping("/initiate")
    @Operation(summary = "Создать ссылку", description = "Создание ссылки на заказ билетов на timepad " +
            "с предзаполнением данных пользователя")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Не найдено событие"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun initiateOrder(
        @Schema(
            description = "Данные для создания ссылки",
            required = true,
            example = """
                {
	                "eventId": 12345,
                    "userId": 67890
                }
                """
        )
        @RequestBody
        request: InitiateOrderRequest
    ): ResponseEntity<*> {
        val redirectUrl = orderManageService.generateUrl(request)
        return redirectUrl.toResponseEntity()
    }

    @GetMapping("/users/{userId}")
    @Operation(summary = "Получить список заказов", description = "Получение списка заказов" +
            " для конкретного пользователя")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun getUserOrders(
        @Parameter(
            description = "ID пользователя",
            example = "12345",
            required = true
        )
        @PathVariable
        @Positive(message = "userId must be positive")
        userId: Long
    ): ResponseEntity<*> {
        val result = orderManageService.getOrderUserRelation(userId)
        return result.toResponseEntity()
    }
}
