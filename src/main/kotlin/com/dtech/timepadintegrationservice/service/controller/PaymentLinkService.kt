package com.dtech.timepadintegrationservice.service.controller

import com.dtech.timepadintegrationservice.component.exceptions.outputExceptions.OutputExceptionHandler
import com.dtech.timepadintegrationservice.model.dto.userData.PaymentLink
import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import org.springframework.http.HttpStatus
import com.dtech.timepadintegrationservice.model.dto.controller.Result
import org.springframework.http.HttpHeaders
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException

@Service
class PaymentLinkService(
    val orderLocalRepo: OrderLocalRepo,
    val handler: OutputExceptionHandler,
) {
    fun getPaymentLink(orderId: Long): Result<PaymentLink> {
        try{
            val order = orderLocalRepo.findFirstByOrderId(orderId)
                ?: throw HttpClientErrorException.create(
                    HttpStatus.NOT_FOUND,
                    "Order not found",
                    HttpHeaders(),
                    "Order not found".toByteArray(),
                    Charsets.UTF_8
                )

            return order.paymentLink?.let { link ->
                Result.Success(
                    PaymentLink(
                        paymentLink = link,
                        orderId = orderId.toString(),
                        status = order.statusName.name
                    )
                )
            } ?: throw HttpClientErrorException.create(
                HttpStatus.NOT_FOUND,
                "Payment link not available",
                HttpHeaders(),
                "Payment link not available".toByteArray(),
                Charsets.UTF_8
            )
        } catch (e: Exception) {
            return handler.handleOutputException(e)
        }
    }
}