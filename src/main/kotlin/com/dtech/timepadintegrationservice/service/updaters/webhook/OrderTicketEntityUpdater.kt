package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.WebhookOrderTicketEntity
import org.springframework.stereotype.Service

@Service
class OrderTicketEntityUpdater {
    fun update(existing: WebhookOrderTicketEntity, new: WebhookOrderTicketEntity) {
        existing.apply {
            updateSimpleFields(new)
            updateAnswers(new.answers)
            updateAttendance(new.attendance)
            updatePlace(new.place)
        }
    }
    private fun WebhookOrderTicketEntity.updateSimpleFields(new: WebhookOrderTicketEntity) {
        number = new.number
        priceNominal = new.priceNominal
        personalLink = new.personalLink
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
        codeEan13 = new.codeEan13
        codeEan8 = new.codeEan8
        codePrinted = new.codePrinted
    }
    private fun WebhookOrderTicketEntity.updateAnswers(newAnswers: Map<String, String>) {
        if (this.answers != newAnswers) {
            this.answers.clear()
            this.answers.putAll(newAnswers)
        }
    }
    private fun WebhookOrderTicketEntity.updateAttendance(newAttendance: Map<String, String>) {
        if (this.attendance != newAttendance) {
            this.attendance.clear()
            this.attendance.putAll(newAttendance)
        }
    }
    private fun WebhookOrderTicketEntity.updatePlace(newPlace: Map<String, String>) {
        if (this.place != newPlace) {
            this.place.clear()
            this.place.putAll(newPlace)
        }
    }
}