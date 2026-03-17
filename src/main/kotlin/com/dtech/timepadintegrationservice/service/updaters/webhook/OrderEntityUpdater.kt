package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Service

@Service
class OrderEntityUpdater {

    fun update(existing: OrderWebhookEntity, new: OrderWebhookEntity) {
        existing.apply {
            hookGeneratedAt = new.hookGeneratedAt
            hookTriggeredAt = new.hookTriggeredAt
            createdAt = new.createdAt
            statusName = new.statusName
            statusTitle = new.statusTitle
            mail = new.mail
            paymentAmount = new.paymentAmount
            paymentLink = new.paymentLink
            eventId = new.eventId
            bookingRef = new.bookingRef
            referrerCampaign = new.referrerCampaign
            referrerMedium = new.referrerMedium
            referrerSource = new.referrerSource
            subscribedToNewsletter = new.subscribedToNewsletter
            lastModifiedDate = new.lastModifiedDate

            updateAnswers(new.answers)
            updatePromocodes(new.promocodes)
            updateTickets(new.tickets)
        }
    }

    private fun OrderWebhookEntity.updateAnswers(newAnswers: Map<String, String>) {
        this.answers.clear()
        this.answers.putAll(newAnswers)
    }

    private fun OrderWebhookEntity.updatePromocodes(newPromocodes: Map<String, String>) {
        this.promocodes.clear()
        this.promocodes.putAll(newPromocodes)
    }

    private fun OrderWebhookEntity.updateTickets(newTickets: List<WebhookOrderTicketEntity>) {
        val existingTicketsMap = this.tickets.associateBy { it.ticketId }.toMutableMap()

        val updatedTickets = mutableListOf<WebhookOrderTicketEntity>()

        newTickets.forEach { newTicket ->
            val existingTicket = existingTicketsMap[newTicket.ticketId]
            if (existingTicket != null) {
                OrderTicketEntityUpdater().update(existingTicket, newTicket)
                updatedTickets.add(existingTicket)
                existingTicketsMap.remove(newTicket.ticketId)
            } else {
                val ticketCopy = newTicket.copyForOrder(this)
                updatedTickets.add(ticketCopy)
            }
        }

        this.tickets.clear()
        this.tickets.addAll(updatedTickets)
    }
}