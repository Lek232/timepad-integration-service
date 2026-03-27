package com.dtech.timepadintegrationservice.service.mapper.webhook

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Service
import java.time.OffsetDateTime

@Service
class OrderWebhookMapper {

    fun toEntity(dto: OrderWebhookDto): OrderWebhookEntity {

        val order = OrderWebhookEntity(
            orderId = dto.id,
            createdAt = dto.createdAt,
            statusName = dto.status.name,
            statusTitle = dto.status.name.getTitle(),
            mail = dto.mail,
            paymentAmount = dto.payment.amount,
            paymentLink = dto.payment.paymentLink,
            eventId = dto.event.id,
            bookingRef = dto.bookingRef,
            referrerCampaign = dto.referrer.campaign,
            referrerMedium = dto.referrer.medium,
            referrerSource = dto.referrer.source,
            subscribedToNewsletter = dto.subscribedToNewsletter,
            tickets = mutableListOf(),
            answers = dto.answers?.toMutableMap() ?: mutableMapOf(),
            promocodes = dto.promocodes?.toMutableMap() ?: mutableMapOf(),
            hookGuid = dto.hookGuid,
            hookGeneratedAt = dto.hookGeneratedAt,
            hookTriggeredAt = dto.hookTriggeredAt,
            lastModifiedDate = OffsetDateTime.now()
        )

        val tickets = dto.tickets.map { ticketDto ->
            WebhookOrderTicketEntity(
                id = 0,
                order = order,
                ticketId = ticketDto.id,
                number = ticketDto.number,
                priceNominal = ticketDto.priceNominal ?: "",
                personalLink = ticketDto.personalLink,
                ticketTypeId = ticketDto.ticketType.id,
                ticketTypeName = ticketDto.ticketType.name,
                ticketTypeDescription = ticketDto.ticketType.description ?: "",
                ticketTypePrice = ticketDto.ticketType.price,
                ticketTypeStatus = ticketDto.ticketType.status ?: "",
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
                codePrinted = ticketDto.codes.printedCode,
                answers = ticketDto.answers.toMutableMap(),
                attendance = ticketDto.attendance.toMutableMap(),
                place = ticketDto.place.toMutableMap(),
            )
        }.toMutableList()

        return order.copy(tickets = tickets)
    }
}