package com.dtech.timepadintegrationservice.component.mapper.webhook

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookTicketCodes
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookEvent
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookPayment
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookReferrer
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookStatus
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketTypeEntity
import com.dtech.timepadintegrationservice.service.TicketTypeService
import org.springframework.stereotype.Component

@Component
class OrderWebhookMapper (
    val ticketTypeService: TicketTypeService
){

    fun toOrderEntity(dto: OrderWebhookDto): OrderWebhookEntity {
        val ticketTypeCache = mutableMapOf<Long, WebhookOrderTicketTypeEntity>()

        dto.tickets.forEach { ticketDto ->
            val typeId = ticketDto.ticketType.id
            if (!ticketTypeCache.containsKey(typeId)) {
                ticketTypeCache[typeId] = ticketTypeService.getOrCreateTicketType(
                    OrderWebhookDto.TicketTypeDto(
                        id = ticketDto.ticketType.id,
                        name = ticketDto.ticketType.name,
                        description = ticketDto.ticketType.description,
                        buyAmountMin = ticketDto.ticketType.buyAmountMin,
                        buyAmountMax = ticketDto.ticketType.buyAmountMax,
                        price = ticketDto.ticketType.price,
                        isPromocodeLocked = ticketDto.ticketType.isPromocodeLocked,
                        remaining = ticketDto.ticketType.remaining,
                        saleEndsAt = ticketDto.ticketType.saleEndsAt,
                        isActive = ticketDto.ticketType.isActive,
                        adPartnerProfit = ticketDto.ticketType.adPartnerProfit,
                        sendPersonalLinks = ticketDto.ticketType.sendPersonalLinks,
                        status = ticketDto.ticketType.status
                    )
                )
            }
        }

        return OrderWebhookEntity(
            hookGuid = dto.hookGuid,
            orderId = dto.id,
            createdAt = dto.createdAt,
            status = WebhookStatus(
                statusName = dto.status.name,
                statusTitle = dto.status.title
            ),
            mail = dto.mail,
            payment = WebhookPayment(paymentAmount = dto.payment.amount),
            tickets = dto.tickets.map { ticketDto ->
                WebhookOrderTicketEntity(
                    orderWebhookGuid = dto.hookGuid,
                    ticketId = ticketDto.id,
                    number = ticketDto.number,
                    priceNominal = ticketDto.priceNominal,
                    answers = ticketDto.answers,
                    ticketType = ticketTypeCache[ticketDto.ticketType.id],
                    attendance = ticketDto.attendance,
                    place = ticketDto.place,
                    codes = WebhookTicketCodes(
                        ean13 = ticketDto.codes.ean13,
                        ean8 = ticketDto.codes.ean8,
                        printedCode = ticketDto.codes.printedCode
                    ),
                    personalLink = ticketDto.personalLink
                )
            }.toMutableList(),
            answers = dto.answers,
            promocodes = dto.promocodes,
            event = WebhookEvent(eventId = dto.event.id),
            referrer = WebhookReferrer(
                referrerCampaign = dto.referrer.campaign,
                referrerMedium = dto.referrer.medium,
                referrerSource = dto.referrer.source
            ),
            subscribedToNewsletter = dto.subscribedToNewsletter,
            hookGeneratedAt = dto.hookGeneratedAt,
            hookTriggeredAt = dto.hookTriggeredAt
        )
    }
}