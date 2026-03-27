package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.model.dto.request.InitiateOrderRequest
import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import com.dtech.timepadintegrationservice.repository.local.UserOrderRelationRepo
import org.springframework.stereotype.Service

@Service
class OrderManageService(
    val userOrderRelationRepo: UserOrderRelationRepo,
    val orderLocalRepo: OrderLocalRepo,
    val redirect: RedirectService,
) {

    fun getOrderUserRelation(userId: Long): List<Map<String, String>> {
        val relations = userOrderRelationRepo.findAllByUserId(userId)
        val result = relations.map { relation ->
            val order = relation.orderId.takeIf { it != null }?.let {
                orderLocalRepo.findFirstByOrderId(it)
            }
            mapOf(
                "bookingRef" to relation.bookingRef,
                "eventId" to relation.eventId.toString(),
                "createdAt" to relation.createdAt.toString(),
                "orderId" to (relation.orderId?.toString() ?: ""),
                "orderStatus" to (order?.statusName?.name ?: ""),
                "paymentLink" to (order?.paymentLink ?: "")
            )
        }
        return result
    }

    fun generateUrl(request: InitiateOrderRequest): String{
        val generatedUrl = redirect.generateRedirectUrl(request.eventId, request.userId)
        return generatedUrl
    }
}