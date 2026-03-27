package com.dtech.timepadintegrationservice.service.updaters.local


import com.dtech.timepadintegrationservice.model.dto.status.OrderStatus
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderEntity
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderTicketEntity
import org.slf4j.Logger
import org.springframework.stereotype.Service

@Service
class LocalOrderEntityUpdater(
    val log: Logger,
) {

    fun update(existing: LocalOrderEntity, new: LocalOrderEntity): LocalOrderEntity {
        val (newStatus, newStatusTitle) = determineNewStatus(existing.statusName, new.statusName, existing.orderId)

        return existing.copy(
            statusName = newStatus,
            statusTitle = newStatusTitle,
            mail = new.mail,
            paymentAmount = new.paymentAmount,
            paymentLink = new.paymentLink,
            eventId = new.eventId,
            bookingRef = existing.bookingRef ?: new.bookingRef,
            referrerCampaign = new.referrerCampaign,
            referrerMedium = new.referrerMedium,
            referrerSource = new.referrerSource,
            subscribedToNewsletter = new.subscribedToNewsletter,
            answers = new.answers.toMutableMap(),
            promocodes = new.promocodes.toMutableMap(),
            tickets = updateTickets(existing.tickets, new.tickets, existing)
        )
    }

    private fun determineNewStatus(
        currentStatus: OrderStatus,
        newStatus: OrderStatus,
        orderId: Long
    ): Pair<OrderStatus, String> {
        return if (currentStatus.canTransitionTo(newStatus)) {
            newStatus to newStatus.getTitle()
        } else {
            if (currentStatus != newStatus) {
                log.warn("Invalid status transition Order ID: $orderId from $currentStatus to $newStatus")
            }
            currentStatus to currentStatus.getTitle()
        }
    }

    private fun updateTickets(
        existingTickets: List<LocalOrderTicketEntity>,
        newTickets: List<LocalOrderTicketEntity>,
        order: LocalOrderEntity
    ): MutableList<LocalOrderTicketEntity> {
        val existingTicketMap = existingTickets.associateBy { it.ticketId }

        return newTickets.map { newTicket ->
            val existing = existingTicketMap[newTicket.ticketId]

            if (existing != null) {
                LocalOrderTicketEntity(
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
                LocalOrderTicketEntity(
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