package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/payment")
class PaymentLinkController(
    val orderLocalRepo: OrderLocalRepo,
) {
    @GetMapping("/{orderId}/payment-link")
    fun getPaymentLink(@PathVariable orderId: Long): ResponseEntity<Map<String, String>> {
        val order = orderLocalRepo.findFirstByOrderId(orderId)
            ?: return ResponseEntity.notFound().build()

        return order.paymentLink?.let { link ->
            ResponseEntity.ok(mapOf(
                "paymentLink" to link,
                "orderId" to orderId.toString(),
                "status" to order.statusName.name
            ))
        } ?: ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf(
            "error" to "Payment link not available",
            "message" to "Ссылка на оплату отсутствует для заказа в статусе ${order.statusTitle}"
        ))
    }
}