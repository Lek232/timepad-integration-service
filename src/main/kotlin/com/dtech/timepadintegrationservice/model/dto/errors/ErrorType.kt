package com.dtech.timepadintegrationservice.model.dto.errors

enum class ErrorType(
    val errorCode: String,
    val defaultMessage: String
) {
    SERVICE_UNAVAILABLE(
        "503",
        "Сервис временно недоступен"
    ),
    TIMEOUT(
        "504",
        "Сервис не ответил вовремя"
    ),
    INTERNAL_ERROR(
        "500",
        "Внутренняя ошибка сервера"
    ),
    NOT_FOUND(
        "404",
        "Ресурс не найден"
    ),
    BAD_REQUEST(
        "400",
        "Некорректный запрос"
    ),
    CONFLICT(
        "409",
        "Дублирование данных"
    ),
    FORBIDDEN(
        "403",
        "Доступ запрещен"
    );

    fun createResponse(message: String? = null): ErrorResponse =
        ErrorResponse(
            error = errorCode,
            message = message ?: defaultMessage
        )
}