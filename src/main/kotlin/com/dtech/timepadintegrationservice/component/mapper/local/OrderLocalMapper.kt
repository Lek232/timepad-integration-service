package com.dtech.timepadintegrationservice.component.mapper.local

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.entity.local.order.OrderLocalEntity
import com.dtech.timepadintegrationservice.model.entity.local.order.OrderTicketLocalEntity
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalPayment
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalStatus
import com.dtech.timepadintegrationservice.model.entity.local.order.OrderTicketTypeLocalEntity
import com.dtech.timepadintegrationservice.model.entity.local.order.Codes
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalEvent
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalReferrer
import org.springframework.stereotype.Component

@Component
class OrderLocalMapper {

    fun toOrderEntity(dto: OrderWebhookDto): OrderLocalEntity {
        return OrderLocalEntity(
            orderId = dto.id,
            createdAt = dto.createdAt,
            status = LocalStatus(
                statusName = dto.status.name,
                statusTitle = dto.status.title
            ),
            mail = dto.mail,
            payment = LocalPayment(paymentAmount = dto.payment.amount),
            tickets = dto.tickets.map { ticketDto ->
                OrderTicketLocalEntity(
                    ticketId = ticketDto.id,
                    number = ticketDto.number,
                    priceNominal = ticketDto.priceNominal,
                    answers = ticketDto.answers,
                    ticketType = OrderTicketTypeLocalEntity(
                        ticketTypeId = ticketDto.ticketType.id,
                        ticketName = ticketDto.ticketType.name,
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
                    ),
                    attendance = ticketDto.attendance,
                    place = ticketDto.place,
                    codes = Codes(
                        ean13 = ticketDto.codes.ean13,
                        ean8 = ticketDto.codes.ean8,
                        printedCode = ticketDto.codes.printedCode
                    ),
                    personalLink = ticketDto.personalLink
                )
            }.toMutableList(),
            answers = dto.answers,
            promocodes = dto.promocodes,
            event = LocalEvent(eventId = dto.event.id),
            referrer = LocalReferrer(
                referrerCampaign = dto.referrer.campaign,
                referrerMedium = dto.referrer.medium,
                referrerSource = dto.referrer.source
            ),
            subscribedToNewsletter = dto.subscribedToNewsletter,
        )
    }
}