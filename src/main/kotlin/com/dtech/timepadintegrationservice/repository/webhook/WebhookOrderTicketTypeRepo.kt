package com.dtech.timepadintegrationservice.repository.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketTypeEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface WebhookOrderTicketTypeRepo : JpaRepository<WebhookOrderTicketTypeEntity, Long> {

    fun findByTicketTypeId(ticketTypeId: Long): WebhookOrderTicketTypeEntity?

    fun existsByTicketTypeId(ticketTypeId: Long): Boolean
}