package com.dtech.timepadintegrationservice.component.exceptions.exceptionsHandling

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException
import java.net.ConnectException
import java.net.SocketTimeoutException

@Component
class OutputExceptionHandler {

    fun handleOutputException(e: Exception): ResponseEntity<Any> =
        when (e) {
            is HttpClientErrorException ->
                ResponseEntity
                    .status(e.statusCode)
                    .body(e.responseBodyAsString)

            is ConnectException -> {
                ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(
                        mapOf(
                            "error" to "Timepad service unavailable",
                            "message" to "Сервис временно недоступен"
                        )
                    )
            }

            is SocketTimeoutException -> {
                ResponseEntity
                    .status(HttpStatus.GATEWAY_TIMEOUT)
                    .body(
                        mapOf(
                            "error" to "Timeout",
                            "message" to "Сервис не ответил вовремя"
                        )
                    )
            }

            else -> {
                ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                        mapOf(
                            "error" to "Internal error",
                            "message" to "Внутренняя ошибка сервера"
                        )
                    )
            }
        }
}