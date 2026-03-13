package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Service

@Service
class OrderTicketEntityUpdater {

    fun update(existing: WebhookOrderTicketEntity, new: WebhookOrderTicketEntity) {
        existing.apply {
            number = new.number
            priceNominal = new.priceNominal
            personalLink = new.personalLink

            // Ticket Type поля
            ticketTypeId = new.ticketTypeId
            ticketTypeName = new.ticketTypeName
            ticketTypeDescription = new.ticketTypeDescription
            ticketTypePrice = new.ticketTypePrice
            ticketTypeBuyAmountMin = new.ticketTypeBuyAmountMin
            ticketTypeBuyAmountMax = new.ticketTypeBuyAmountMax
            ticketTypeIsPromocodeLocked = new.ticketTypeIsPromocodeLocked
            ticketTypeRemaining = new.ticketTypeRemaining
            ticketTypeSaleEndsAt = new.ticketTypeSaleEndsAt
            ticketTypeIsActive = new.ticketTypeIsActive
            ticketTypeAdPartnerProfit = new.ticketTypeAdPartnerProfit
            ticketTypeSendPersonalLinks = new.ticketTypeSendPersonalLinks
            ticketTypeStatus = new.ticketTypeStatus

            // Codes
            codeEan13 = new.codeEan13
            codeEan8 = new.codeEan8
            codePrinted = new.codePrinted

            // Обновляем коллекции
            updateAnswers(new.answers)
            updateAttendance(new.attendance)
            updatePlace(new.place)
        }
    }

    private fun WebhookOrderTicketEntity.updateAnswers(newAnswers: Map<String, String>) {
        this.answers.clear()
        this.answers.putAll(newAnswers)
    }

    private fun WebhookOrderTicketEntity.updateAttendance(newAttendance: Map<String, String>) {
        this.attendance.clear()
        this.attendance.putAll(newAttendance)
    }

    private fun WebhookOrderTicketEntity.updatePlace(newPlace: Map<String, String>) {
        this.place.clear()
        this.place.putAll(newPlace)
    }
}

// Вспомогательный метод в WebhookOrderTicketEntity
fun WebhookOrderTicketEntity.copyForOrder(newOrder: OrderWebhookEntity): WebhookOrderTicketEntity {
    return WebhookOrderTicketEntity().apply {
        ticketId = this@copyForOrder.ticketId
        number = this@copyForOrder.number
        priceNominal = this@copyForOrder.priceNominal
        personalLink = this@copyForOrder.personalLink

        // Ticket Type поля
        ticketTypeId = this@copyForOrder.ticketTypeId
        ticketTypeName = this@copyForOrder.ticketTypeName
        ticketTypeDescription = this@copyForOrder.ticketTypeDescription
        ticketTypePrice = this@copyForOrder.ticketTypePrice
        ticketTypeBuyAmountMin = this@copyForOrder.ticketTypeBuyAmountMin
        ticketTypeBuyAmountMax = this@copyForOrder.ticketTypeBuyAmountMax
        ticketTypeIsPromocodeLocked = this@copyForOrder.ticketTypeIsPromocodeLocked
        ticketTypeRemaining = this@copyForOrder.ticketTypeRemaining
        ticketTypeSaleEndsAt = this@copyForOrder.ticketTypeSaleEndsAt
        ticketTypeIsActive = this@copyForOrder.ticketTypeIsActive
        ticketTypeAdPartnerProfit = this@copyForOrder.ticketTypeAdPartnerProfit
        ticketTypeSendPersonalLinks = this@copyForOrder.ticketTypeSendPersonalLinks
        ticketTypeStatus = this@copyForOrder.ticketTypeStatus

        // Codes
        codeEan13 = this@copyForOrder.codeEan13
        codeEan8 = this@copyForOrder.codeEan8
        codePrinted = this@copyForOrder.codePrinted

        // Коллекции
        answers.putAll(this@copyForOrder.answers)
        attendance.putAll(this@copyForOrder.attendance)
        place.putAll(this@copyForOrder.place)

        // Связь с новым заказом
        order = newOrder
    }
}