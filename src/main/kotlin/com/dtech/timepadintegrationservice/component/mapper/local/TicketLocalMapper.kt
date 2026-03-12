package com.dtech.timepadintegrationservice.component.mapper.local

import com.dtech.timepadintegrationservice.model.dto.webhooks.ticket.TicketWebhookDto
import com.dtech.timepadintegrationservice.model.entity.local.ticket.LocalTicketAux
import com.dtech.timepadintegrationservice.model.entity.local.ticket.TicketLocalAnswerEntity
import com.dtech.timepadintegrationservice.model.entity.local.ticket.TicketLocalEntity

import org.springframework.stereotype.Component

@Component
class TicketLocalMapper {

    fun toTicketEntity(dto: TicketWebhookDto): TicketLocalEntity {
        return TicketLocalEntity(
            ticketId = dto.id,
            eventId = dto.eventId,
            organizationId = dto.organizationId,
            orderId = dto.orderId,
            regDate = dto.regDate,
            regId = dto.regId,
            status = dto.status,
            statusRaw = dto.statusRaw,
            email = dto.email,
            surname = dto.surname,
            name = dto.name,
            attended = dto.attended,
            code = dto.code,
            barcode = dto.barcode,
            priceNominal = dto.priceNominal,
            amount = dto.amount,
            orgName = dto.orgName,
            eventName = dto.eventName,
            eventCity = dto.eventCity,
            eventPlace = dto.eventPlace,
            aux = LocalTicketAux(
                useTicketRemind = dto.aux.useTicketRemind
            ),
        ).apply {
            answers = dto.answers.map { answerDto ->
                TicketLocalAnswerEntity(
                    ticketQuestionId = answerDto.id,
                    questionType = answerDto.type,
                    questionName = answerDto.name,
                    mandatory = answerDto.mandatory,
                    questionValue = answerDto.value
                ).also { answerEntity ->
                    answerEntity.ticketWebhook = this@apply
                }
            }.toMutableList()
        }
    }
}