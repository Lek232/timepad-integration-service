package com.dtech.timepadintegrationservice.repository.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderWebhookRepo : JpaRepository<OrderWebhookEntity, Long> {

    fun findFirstByHookGuid(hookGuid: String): OrderWebhookEntity?

    fun findFirstByOrderIdOrderByHookTriggeredAtDesc(orderId: Long): OrderWebhookEntity?
}