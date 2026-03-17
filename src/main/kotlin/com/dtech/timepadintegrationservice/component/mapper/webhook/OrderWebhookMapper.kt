package com.dtech.timepadintegrationservice.component.mapper.webhook

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Component
import java.time.OffsetDateTime

@Component
class OrderWebhookMapper {

    fun toEntity(dto: OrderWebhookDto): OrderWebhookEntity {
        val orderEntity = OrderWebhookEntity().apply {
            hookGuid = dto.hookGuid
            hookGeneratedAt = dto.hookGeneratedAt
            hookTriggeredAt = dto.hookTriggeredAt
            createdAt = dto.createdAt
            orderId = dto.id
            statusName = dto.status.name
            statusTitle = dto.status.title
            mail = dto.mail
            paymentAmount = dto.payment.amount
            paymentLink = dto.payment.paymentLink
            eventId = dto.event.id
            bookingRef = dto.bookingRef
            referrerCampaign = dto.referrer.campaign
            referrerMedium = dto.referrer.medium
            referrerSource = dto.referrer.source
            subscribedToNewsletter = dto.subscribedToNewsletter
            lastModifiedDate = OffsetDateTime.now()
            answers.putAll(dto.answers.toMutableMap())
            promocodes.putAll(dto.promocodes.toMutableMap())
        }

        orderEntity.tickets = dto.tickets.map { ticketDto ->
            WebhookOrderTicketEntity().apply {
                ticketId = ticketDto.id
                number = ticketDto.number
                priceNominal = ticketDto.priceNominal
                personalLink = ticketDto.personalLink
                ticketTypeId = ticketDto.ticketType.id
                ticketTypeName = ticketDto.ticketType.name
                ticketTypeDescription = ticketDto.ticketType.description
                ticketTypePrice = ticketDto.ticketType.price
                ticketTypeBuyAmountMin = ticketDto.ticketType.buyAmountMin
                ticketTypeBuyAmountMax = ticketDto.ticketType.buyAmountMax
                ticketTypeIsPromocodeLocked = ticketDto.ticketType.isPromocodeLocked
                ticketTypeRemaining = ticketDto.ticketType.remaining
                ticketTypeSaleEndsAt = ticketDto.ticketType.saleEndsAt
                ticketTypeIsActive = ticketDto.ticketType.isActive
                ticketTypeAdPartnerProfit = ticketDto.ticketType.adPartnerProfit
                ticketTypeSendPersonalLinks = ticketDto.ticketType.sendPersonalLinks
                ticketTypeStatus = ticketDto.ticketType.status
                codeEan13 = ticketDto.codes.ean13
                codeEan8 = ticketDto.codes.ean8
                codePrinted = ticketDto.codes.printedCode
                answers.putAll(ticketDto.answers.toMutableMap())
                attendance.putAll(ticketDto.attendance.toMutableMap())
                place.putAll(ticketDto.place.toMutableMap())
                order = orderEntity
            }
        }.toMutableList()
        return orderEntity
    }
}