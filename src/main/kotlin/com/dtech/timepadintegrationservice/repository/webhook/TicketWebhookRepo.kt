package com.dtech.timepadintegrationservice.repository.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.ticket.TicketWebhookEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TicketWebhookRepo : JpaRepository<TicketWebhookEntity, Long> {

    fun findFirstByHookGuid(hookGuid: String): TicketWebhookEntity?
}