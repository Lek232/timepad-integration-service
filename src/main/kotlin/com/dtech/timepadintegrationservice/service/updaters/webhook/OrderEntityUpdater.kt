package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Service

@Service
class OrderEntityUpdater {

    fun update(existing: OrderWebhookEntity, new: OrderWebhookEntity) {
        existing.apply {
            updateSimpleFields(new)
            updateAnswers(new.answers)
            updatePromocodes(new.promocodes)
            updateTickets(new.tickets)
        }
    }

    private fun OrderWebhookEntity.updateSimpleFields(new: OrderWebhookEntity) {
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
    }

    private fun OrderWebhookEntity.updateAnswers(newAnswers: Map<String, String>) {
        if (this.answers != newAnswers) {
            this.answers.clear()
            this.answers.putAll(newAnswers)
        }
    }

    private fun OrderWebhookEntity.updatePromocodes(newPromocodes: Map<String, String>) {
        if (this.promocodes != newPromocodes) {
            this.promocodes.clear()
            this.promocodes.putAll(newPromocodes)
        }
    }

    private fun OrderWebhookEntity.updateTickets(newTickets: List<WebhookOrderTicketEntity>) {
        val ticketsToRemove = this.tickets.filter { existingTicket ->
            newTickets.none { it.ticketId == existingTicket.ticketId }
        }

        this.tickets.removeAll(ticketsToRemove)

        newTickets.forEach { newTicket ->
            val existingTicket = this.tickets.find { it.ticketId == newTicket.ticketId }

            if (existingTicket != null) {
                OrderTicketEntityUpdater().update(existingTicket, newTicket)
            } else {
                newTicket.order = this
                this.tickets.add(newTicket)
            }
        }
    }
}