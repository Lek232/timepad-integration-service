package com.dtech.timepadintegrationservice.service.controller

import com.dtech.timepadintegrationservice.component.exceptions.outputExceptions.OutputExceptionHandler
import com.dtech.timepadintegrationservice.model.dto.request.InitiateOrderRequest
import com.dtech.timepadintegrationservice.model.dto.controller.Result
import com.dtech.timepadintegrationservice.model.dto.userData.OrderUserRelationDto
import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import com.dtech.timepadintegrationservice.repository.local.UserOrderRelationRepo
import org.springframework.stereotype.Service

@Service
class OrderManageService(
    val userOrderRelationRepo: UserOrderRelationRepo,
    val orderLocalRepo: OrderLocalRepo,
    val redirect: RedirectService,
    val handler: OutputExceptionHandler,
) {

    fun getOrderUserRelation(userId: Long): Result<List<OrderUserRelationDto>> {
        val relations = userOrderRelationRepo.findAllByUserId(userId)
        val result = relations.map { relation ->
            val order = relation.orderId.takeIf { it != null }?.let {
                orderLocalRepo.findFirstByOrderId(it)
            }
            OrderUserRelationDto(
                 relation.bookingRef,
                 relation.eventId.toString(),
                 relation.createdAt.toString(),
                 relation.orderId?.toString() ?: "",
                 order?.statusName?.name ?: "",
                 order?.paymentLink ?: ""
            )
        }
        return Result.Success(result)
    }

    fun generateUrl(request: InitiateOrderRequest): Result<String>{
        try {
            val generatedUrl = redirect.generateRedirectUrl(request.eventId, request.userId)
            return Result.Success(generatedUrl)
        } catch (e: Exception) {
            return handler.handleOutputException(e)
        }
    }
}