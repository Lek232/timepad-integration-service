package com.dtech.timepadintegrationservice.service.updaters.local


import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderEntity
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderTicketEntity
import org.slf4j.Logger
import org.springframework.stereotype.Service

@Service
class LocalOrderEntityUpdater(
    val log: Logger,
) {

    fun update(existing: LocalOrderEntity, new: LocalOrderEntity) {
        existing.apply {
            val currentStatus = this.statusName
            val canTransition = currentStatus.canTransitionTo(new.statusName)

            if (canTransition) {
                this.statusName = new.statusName
                this.statusTitle = new.statusName.getDescription()
            } else if (currentStatus != new.statusName) {
                log.warn("Invalid status transition Order ID: ${this.orderId}")
                this.statusTitle = currentStatus.getDescription()
            }
            mail = new.mail
            paymentAmount = new.paymentAmount
            paymentLink = new.paymentLink
            eventId = new.eventId
            referrerCampaign = new.referrerCampaign
            referrerMedium = new.referrerMedium
            referrerSource = new.referrerSource
            bookingRef = new.bookingRef
            subscribedToNewsletter = new.subscribedToNewsletter
            updateAnswers(new.answers)
            updatePromocodes(new.promocodes)
            updateTickets(new.tickets)
        }
    }

    private fun LocalOrderEntity.updateAnswers(newAnswers: Map<String, String>) {
        this.answers.clear()
        this.answers.putAll(newAnswers)
    }

    private fun LocalOrderEntity.updatePromocodes(newPromocodes: Map<String, String>) {
        this.promocodes.clear()
        this.promocodes.putAll(newPromocodes)
    }

    private fun LocalOrderEntity.updateTickets(newTickets: List<LocalOrderTicketEntity>) {
        val existingTicketsMap = this.tickets.associateBy { it.ticketId }.toMutableMap()

        val updatedTickets = mutableListOf<LocalOrderTicketEntity>()

        newTickets.forEach { newTicket ->
            val existingTicket = existingTicketsMap[newTicket.ticketId]
            if (existingTicket != null) {
                LocalOrderTicketEntityUpdater().update(existingTicket, newTicket)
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
