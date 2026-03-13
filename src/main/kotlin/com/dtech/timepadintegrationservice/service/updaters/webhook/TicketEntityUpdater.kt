package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.ticket.TicketWebhookEntity
import org.springframework.stereotype.Service

@Service
class TicketEntityUpdater {

    fun update(existing: TicketWebhookEntity, new: TicketWebhookEntity) {
        existing.apply {
            hookTriggeredAt = new.hookTriggeredAt
            ticketId = new.ticketId
            eventId = new.eventId
            organizationId = new.organizationId
            orderId = new.orderId
            regDate = new.regDate
            regId = new.regId
            status = new.status
            statusRaw = new.statusRaw
            email = new.email
            surname = new.surname
            name = new.name
            attended = new.attended
            code = new.code
            barcode = new.barcode
            priceNominal = new.priceNominal
            amount = new.amount
            answers = new.answers
            aux = new.aux
            orgName = new.orgName
            eventName = new.eventName
            eventCity = new.eventCity
            eventPlace = new.eventPlace
            lastModifiedDate = new.lastModifiedDate
        }
    }
}