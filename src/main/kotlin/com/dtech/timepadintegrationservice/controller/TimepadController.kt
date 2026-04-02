package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.component.TimepadClient
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.constraints.Positive

@RestController
@RequestMapping("/api/events")
@Tag(name = "Timepad Controller", description = "Взаимодействия с timepad")
class TimepadController(
    private val timepadClient: TimepadClient,
) {

    @GetMapping
    @Operation(summary = "Получить все события")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun getAllEvents(): ResponseEntity<*> =
        timepadClient.getEventsList().toResponseEntity()

    @GetMapping("/{eventId}")
    @Operation(
        summary = "Получить событие по id",
        description = "Введите id"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Событие с заданным id не найдено"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun getEventById(
        @Parameter(
            description = "id события",
            example = "12345",
            required = true,
        )
        @PathVariable
        @Positive(message = "eventId must be positive")
        eventId: Long): ResponseEntity<*> =
        timepadClient.getEvent(eventId).toResponseEntity()

    @PatchMapping("/{eventId}/orders/{orderId}/approve")
    @Operation(
        summary = "Подтвердить заказ",
        description = "Введите id события и id заказа"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Ресурс не найден"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun approveOrder(
        @Parameter(
            description = "id события",
            example = "12345",
            required = true,
        )
        @PathVariable
        @Positive(message = "eventId must be positive")
        eventId: Long,
        @Parameter(
            description = "id заказа",
            example = "67890",
            required = true,
        )
        @PathVariable
        @Positive(message = "orderId must be positive")
        orderId: Long
    ): ResponseEntity<*> =
        timepadClient.approveOrder(eventId, orderId).toResponseEntity()

    @PatchMapping("/{eventId}/orders/{orderId}/reject")
    @Operation(
        summary = "Отклонить заказ",
        description = "Введите id события и id заказа"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Ресурс не найден"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun rejectOrder(
        @Parameter(
            description = "id события",
            example = "12345",
            required = true,
        )
        @PathVariable
        @Positive(message = "eventId must be positive")
        eventId: Long,
        @Parameter(
            description = "id заказа",
            example = "67890",
            required = true,
        )
        @PathVariable
        @Positive(message = "orderId must be positive")
        orderId: Long
    ): ResponseEntity<*> =
        timepadClient.rejectOrder(eventId, orderId).toResponseEntity()

    @PatchMapping("/{eventId}/orders/{orderId}/delete")
    @Operation(
        summary = "Удалить заказ",
        description = "Введите id события и id заказа"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Ресурс не найден"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun deleteOrder(
        @Parameter(
            description = "id события",
            example = "12345",
            required = true,
        )
        @PathVariable
        @Positive(message = "eventId must be positive")
        eventId: Long,
        @Parameter(
            description = "id заказа",
            example = "67890",
            required = true,
        )
        @PathVariable
        @Positive(message = "orderId must be positive")
        orderId: Long
    ): ResponseEntity<*> =
        timepadClient.deleteOrder(eventId, orderId).toResponseEntity()
}