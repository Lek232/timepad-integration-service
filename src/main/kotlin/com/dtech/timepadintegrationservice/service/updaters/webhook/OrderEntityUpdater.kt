package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Service

@Service
class OrderEntityUpdater {

    fun update(existing: OrderWebhookEntity, new: OrderWebhookEntity): OrderWebhookEntity {
        val order = existing.copy(
            hookGeneratedAt = new.hookGeneratedAt,
            hookTriggeredAt = new.hookTriggeredAt,
            createdAt = new.createdAt,
            statusName = new.statusName,
            statusTitle = new.statusTitle,
            mail = new.mail,
            paymentAmount = new.paymentAmount,
            paymentLink = new.paymentLink,
            eventId = new.eventId,
            bookingRef = new.bookingRef,
            referrerCampaign = new.referrerCampaign,
            referrerMedium = new.referrerMedium,
            referrerSource = new.referrerSource,
            subscribedToNewsletter = new.subscribedToNewsletter,
            lastModifiedDate = new.lastModifiedDate,
            answers = new.answers.toMutableMap(),
            promocodes = new.promocodes.toMutableMap(),
            tickets = mutableListOf()
        )

        val tickets = createTickets(existing.tickets, new.tickets, order)

        return order.copy(tickets = tickets)
    }

    private fun createTickets(
        existingTickets: List<WebhookOrderTicketEntity>,
        newTickets: List<WebhookOrderTicketEntity>,
        order: OrderWebhookEntity
    ): MutableList<WebhookOrderTicketEntity> {
        val existingTicketMap = existingTickets.associateBy { it.ticketId }

        return newTickets.map { newTicket ->
            val existing = existingTicketMap[newTicket.ticketId]

            if (existing != null) {
                WebhookOrderTicketEntity(
                    id = existing.id,
                    ticketId = existing.ticketId,
                    order = order,
                    number = newTicket.number,
                    priceNominal = newTicket.priceNominal,
                    personalLink = newTicket.personalLink,
                    ticketTypeId = newTicket.ticketTypeId,
                    ticketTypeName = newTicket.ticketTypeName,
                    ticketTypeDescription = newTicket.ticketTypeDescription,
                    ticketTypePrice = newTicket.ticketTypePrice,
                    ticketTypeStatus = newTicket.ticketTypeStatus,
                    ticketTypeBuyAmountMin = newTicket.ticketTypeBuyAmountMin,
                    ticketTypeBuyAmountMax = newTicket.ticketTypeBuyAmountMax,
                    ticketTypeIsPromocodeLocked = newTicket.ticketTypeIsPromocodeLocked,
                    ticketTypeRemaining = newTicket.ticketTypeRemaining,
                    ticketTypeSaleEndsAt = newTicket.ticketTypeSaleEndsAt,
                    ticketTypeIsActive = newTicket.ticketTypeIsActive,
                    ticketTypeAdPartnerProfit = newTicket.ticketTypeAdPartnerProfit,
                    ticketTypeSendPersonalLinks = newTicket.ticketTypeSendPersonalLinks,
                    codeEan13 = newTicket.codeEan13,
                    codeEan8 = newTicket.codeEan8,
                    codePrinted = newTicket.codePrinted,
                    answers = newTicket.answers.toMutableMap(),
                    attendance = newTicket.attendance.toMutableMap(),
                    place = newTicket.place.toMutableMap()
                )
            } else {
                WebhookOrderTicketEntity(
                    id = 0,
                    ticketId = newTicket.ticketId,
                    order = order,
                    number = newTicket.number,
                    priceNominal = newTicket.priceNominal,
                    personalLink = newTicket.personalLink,
                    ticketTypeId = newTicket.ticketTypeId,
                    ticketTypeName = newTicket.ticketTypeName,
                    ticketTypeDescription = newTicket.ticketTypeDescription,
                    ticketTypePrice = newTicket.ticketTypePrice,
                    ticketTypeStatus = newTicket.ticketTypeStatus,
                    ticketTypeBuyAmountMin = newTicket.ticketTypeBuyAmountMin,
                    ticketTypeBuyAmountMax = newTicket.ticketTypeBuyAmountMax,
                    ticketTypeIsPromocodeLocked = newTicket.ticketTypeIsPromocodeLocked,
                    ticketTypeRemaining = newTicket.ticketTypeRemaining,
                    ticketTypeSaleEndsAt = newTicket.ticketTypeSaleEndsAt,
                    ticketTypeIsActive = newTicket.ticketTypeIsActive,
                    ticketTypeAdPartnerProfit = newTicket.ticketTypeAdPartnerProfit,
                    ticketTypeSendPersonalLinks = newTicket.ticketTypeSendPersonalLinks,
                    codeEan13 = newTicket.codeEan13,
                    codeEan8 = newTicket.codeEan8,
                    codePrinted = newTicket.codePrinted,
                    answers = newTicket.answers.toMutableMap(),
                    attendance = newTicket.attendance.toMutableMap(),
                    place = newTicket.place.toMutableMap()
                )
            }
        }.toMutableList()
    }
}