package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketTypeEntity
import com.dtech.timepadintegrationservice.repository.webhook.WebhookOrderTicketTypeRepo
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class TicketTypeService(
    private val ticketTypeRepository: WebhookOrderTicketTypeRepo
) {

    fun getOrCreateTicketType(dto: OrderWebhookDto.TicketTypeDto): WebhookOrderTicketTypeEntity {
        val existingType = ticketTypeRepository.findByTicketTypeId(dto.id)

        return if (existingType != null) {
            updateTicketType(existingType, dto)
            existingType
        } else {
            createTicketType(dto)
        }
    }

    private fun updateTicketType(
        type: WebhookOrderTicketTypeEntity,
        dto: OrderWebhookDto.TicketTypeDto
    ) {
        type.apply {
            ticketName = dto.name
            description = dto.description
            price = dto.price
            buyAmountMin = dto.buyAmountMin
            buyAmountMax = dto.buyAmountMax
            isPromocodeLocked = dto.isPromocodeLocked
            remaining = dto.remaining
            saleEndsAt = dto.saleEndsAt
            isActive = dto.isActive
            adPartnerProfit = dto.adPartnerProfit
            sendPersonalLinks = dto.sendPersonalLinks
            status = dto.status
        }
    }

    private fun createTicketType(dto: OrderWebhookDto.TicketTypeDto): WebhookOrderTicketTypeEntity {
        return WebhookOrderTicketTypeEntity().apply {
            ticketTypeId = dto.id
            ticketName = dto.name
            description = dto.description
            price = dto.price
            buyAmountMin = dto.buyAmountMin
            buyAmountMax = dto.buyAmountMax
            isPromocodeLocked = dto.isPromocodeLocked
            remaining = dto.remaining
            saleEndsAt = dto.saleEndsAt
            isActive = dto.isActive
            adPartnerProfit = dto.adPartnerProfit
            sendPersonalLinks = dto.sendPersonalLinks
            status = dto.status
        }.also { ticketTypeRepository.save(it) }
    }
}