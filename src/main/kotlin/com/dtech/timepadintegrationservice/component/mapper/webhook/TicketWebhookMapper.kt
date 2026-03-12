package com.dtech.timepadintegrationservice.component.mapper.webhook

import com.dtech.timepadintegrationservice.model.dto.webhooks.ticket.TicketWebhookDto
import com.dtech.timepadintegrationservice.model.entity.webhooks.ticket.TicketWebhookAnswerEntity
import com.dtech.timepadintegrationservice.model.entity.webhooks.ticket.WebhookTicketAux
import com.dtech.timepadintegrationservice.model.entity.webhooks.ticket.TicketWebhookEntity
import org.springframework.stereotype.Component

@Component
class TicketWebhookMapper {

    fun toTicketEntity(dto: TicketWebhookDto): TicketWebhookEntity {
        return TicketWebhookEntity(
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
            hookGeneratedAt = dto.hookGeneratedAt,
            hookGuid = dto.hookGuid,
            hookTriggeredAt = dto.hookTriggeredAt,
            orgName = dto.orgName,
            eventName = dto.eventName,
            eventCity = dto.eventCity,
            eventPlace = dto.eventPlace,
            aux = WebhookTicketAux(
                useTicketRemind = dto.aux.useTicketRemind
            ),
        ).apply {
            answers = dto.answers.map { answerDto ->
                TicketWebhookAnswerEntity(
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