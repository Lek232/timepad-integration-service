package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.model.dto.request.InitiateOrderRequest
import com.dtech.timepadintegrationservice.service.OrderManageService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/orders")
class OrderManageController(
    val orderManageService: OrderManageService,
) {
    @PostMapping("/initiate")
    fun initiateOrder(@RequestBody request: InitiateOrderRequest): ResponseEntity<String> {
        val redirectUrl = orderManageService.generateUrl(request)
        return ResponseEntity.ok(redirectUrl)
    }

    @GetMapping("/users/{userId}")
    fun getUserOrders(@PathVariable userId: Long): ResponseEntity<List<Map<String, Any>>> {
        val result = orderManageService.getOrderUserRelation(userId)
        return ResponseEntity.ok(result)
    }
}
