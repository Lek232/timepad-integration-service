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
            updateSimpleFields(new)
            updateAnswers(new.answers)
            updatePromocodes(new.promocodes)
            updateTickets(new.tickets)
        }
    }

    private fun LocalOrderEntity.updateSimpleFields(new: LocalOrderEntity){
        val currentStatus = this.statusName
        val canTransition = currentStatus.canTransitionTo(new.statusName)

        if (canTransition) {
            this.statusName = new.statusName
            this.statusTitle = new.statusName.getTitle()
        } else if (currentStatus != new.statusName) {
            log.warn("Invalid status transition Order ID: ${this.orderId}")
            this.statusTitle = currentStatus.getTitle()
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
    }

    private fun LocalOrderEntity.updateAnswers(newAnswers: Map<String, String>) {
        if (this.answers != newAnswers) {
            this.answers.clear()
            this.answers.putAll(newAnswers)
        }
    }

    private fun LocalOrderEntity.updatePromocodes(newPromocodes: Map<String, String>) {
        if (this.promocodes != newPromocodes) {
            this.promocodes.clear()
            this.promocodes.putAll(newPromocodes)
        }
    }

    private fun LocalOrderEntity.updateTickets(newTickets: List<LocalOrderTicketEntity>) {
        val ticketsToRemove = this.tickets.filter { existing ->
            newTickets.none { it.ticketId == existing.ticketId }
        }

        this.tickets.removeAll(ticketsToRemove)

        newTickets.forEach { newTicket ->
            val existingTicket = this.tickets.find { it.ticketId == newTicket.ticketId }
            if (existingTicket != null) {
                LocalOrderTicketEntityUpdater().update(existingTicket, newTicket)
            } else {
                this.tickets.add(newTicket.copyForOrder(this))
            }
        }
    }
}
