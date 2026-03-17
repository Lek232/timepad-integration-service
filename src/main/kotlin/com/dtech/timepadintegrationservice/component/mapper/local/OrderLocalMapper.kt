package com.dtech.timepadintegrationservice.component.mapper.local

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderEntity
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderTicketEntity
import org.springframework.stereotype.Component


@Component
class OrderLocalMapper {

    fun toEntity(dto: OrderWebhookDto): LocalOrderEntity {
        return LocalOrderEntity().apply {
            orderId = dto.id
            createdAt = dto.createdAt
            statusName = dto.status.name
            statusTitle = statusName.getDescription()
            mail = dto.mail
            paymentAmount = dto.payment.amount
            paymentLink = dto.payment.paymentLink
            eventId = dto.event.id
            bookingRef = dto.bookingRef
            referrerCampaign = dto.referrer.campaign
            referrerMedium = dto.referrer.medium
            referrerSource = dto.referrer.source
            subscribedToNewsletter = dto.subscribedToNewsletter
            answers.putAll(dto.answers)
            promocodes.putAll(dto.promocodes)
            tickets = dto.tickets.map { ticketDto ->
                LocalOrderTicketEntity(
                    order = this,
                    ticketId = ticketDto.id,
                    number = ticketDto.number,
                    priceNominal = ticketDto.priceNominal,
                    personalLink = ticketDto.personalLink,
                    ticketTypeId = ticketDto.ticketType.id,
                    ticketTypeName = ticketDto.ticketType.name,
                    ticketTypeDescription = ticketDto.ticketType.description,
                    ticketTypePrice = ticketDto.ticketType.price,
                    ticketTypeStatus = ticketDto.ticketType.status,
                    ticketTypeBuyAmountMin = ticketDto.ticketType.buyAmountMin,
                    ticketTypeBuyAmountMax = ticketDto.ticketType.buyAmountMax,
                    ticketTypeIsPromocodeLocked = ticketDto.ticketType.isPromocodeLocked,
                    ticketTypeRemaining = ticketDto.ticketType.remaining,
                    ticketTypeSaleEndsAt = ticketDto.ticketType.saleEndsAt,
                    ticketTypeIsActive = ticketDto.ticketType.isActive,
                    ticketTypeAdPartnerProfit = ticketDto.ticketType.adPartnerProfit,
                    ticketTypeSendPersonalLinks = ticketDto.ticketType.sendPersonalLinks,
                    codeEan13 = ticketDto.codes.ean13,
                    codeEan8 = ticketDto.codes.ean8,
                    codePrinted = ticketDto.codes.printedCode
                ).apply {
                    answers.putAll(ticketDto.answers)
                    attendance.putAll(ticketDto.attendance)
                    place.putAll(ticketDto.place)
                }
            }.toMutableList()
        }
    }
}
