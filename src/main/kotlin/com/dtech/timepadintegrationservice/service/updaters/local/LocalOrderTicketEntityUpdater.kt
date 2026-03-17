package com.dtech.timepadintegrationservice.service.updaters.local

import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderTicketEntity
import org.springframework.stereotype.Service


@Service
class LocalOrderTicketEntityUpdater {

    fun update(existing: LocalOrderTicketEntity, new: LocalOrderTicketEntity) {
        existing.apply {
            updateSimpleFields(new)
            updateAnswers(new.answers)
            updateAttendance(new.attendance)
            updatePlace(new.place)
        }
    }

    private fun LocalOrderTicketEntity.updateSimpleFields(new: LocalOrderTicketEntity){
        number = new.number
        priceNominal = new.priceNominal
        personalLink = new.personalLink
        ticketTypeId = new.ticketTypeId
        ticketTypeName = new.ticketTypeName
        ticketTypeDescription = new.ticketTypeDescription
        ticketTypePrice = new.ticketTypePrice
        ticketTypeStatus = new.ticketTypeStatus
        ticketTypeBuyAmountMin = new.ticketTypeBuyAmountMin
        ticketTypeBuyAmountMax = new.ticketTypeBuyAmountMax
        ticketTypeIsPromocodeLocked = new.ticketTypeIsPromocodeLocked
        ticketTypeRemaining = new.ticketTypeRemaining
        ticketTypeSaleEndsAt = new.ticketTypeSaleEndsAt
        ticketTypeIsActive = new.ticketTypeIsActive
        ticketTypeAdPartnerProfit = new.ticketTypeAdPartnerProfit
        ticketTypeSendPersonalLinks = new.ticketTypeSendPersonalLinks
        codeEan13 = new.codeEan13
        codeEan8 = new.codeEan8
        codePrinted = new.codePrinted
    }
    private fun LocalOrderTicketEntity.updateAnswers(newAnswers: Map<String, String>) {
        if (this.answers != newAnswers) {
            this.answers.clear()
            this.answers.putAll(newAnswers)
        }
    }
    private fun LocalOrderTicketEntity.updateAttendance(newAttendance: Map<String, String>) {
        if (this.attendance != newAttendance) {
            this.attendance.clear()
            this.attendance.putAll(newAttendance)
        }
    }
    private fun LocalOrderTicketEntity.updatePlace(newPlace: Map<String, String>) {
        if (this.place != newPlace) {
            this.place.clear()
            this.place.putAll(newPlace)
        }
    }
}
