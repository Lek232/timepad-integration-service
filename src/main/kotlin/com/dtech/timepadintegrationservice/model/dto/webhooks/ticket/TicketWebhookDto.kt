package com.dtech.timepadintegrationservice.model.dto.webhooks.ticket

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

data class TicketWebhookDto(
    @JsonProperty("id")
    val id: String = "",
    @JsonProperty("event_id")
    val eventId: Long = 0,
    @JsonProperty("organization_id")
    val organizationId: Long = 0,
    @JsonProperty("order_id")
    val orderId: Long = 0,
    @JsonProperty("reg_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    val regDate: LocalDateTime = LocalDateTime.now(),
    @JsonProperty("reg_id")
    val regId: Long = 0,
    @JsonProperty("status")
    val status: String = "",
    @JsonProperty("status_raw")
    val statusRaw: String = "",
    @JsonProperty("email")
    val email: String = "",
    @JsonProperty("surname")
    val surname: String = "",
    @JsonProperty("name")
    val name: String = "",
    @JsonProperty("attended")
    val attended: Boolean = false,
    @JsonProperty("code")
    val code: String = "",
    @JsonProperty("barcode")
    val barcode: String = "",
    @JsonProperty("price_nominal")
    val priceNominal: String = "",
    @JsonProperty("amount")
    val amount: Double? = 0.0,
    @JsonProperty("answers")
    val answers: MutableList<Answer> = mutableListOf(),
    @JsonProperty("aux")
    val aux: Aux = Aux(),
    @JsonProperty("org_name")
    val orgName: String = "",
    @JsonProperty("event_name")
    val eventName: String = "",
    @JsonProperty("event_city")
    val eventCity: String = "",
    @JsonProperty("event_place")
    val eventPlace: String = "",
    @JsonProperty("hook_generated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    val hookGeneratedAt: LocalDateTime = LocalDateTime.now(),
    @JsonProperty("hook_guid")
    val hookGuid: String = "",
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    @JsonProperty("hook_triggered_at")
    val hookTriggeredAt: LocalDateTime = LocalDateTime.now()
) {

    data class Answer(
        @JsonProperty("id")
        val id: Long = 0,
        @JsonProperty("type")
        val type: String = "",
        @JsonProperty("name")
        val name: String = "",
        @JsonProperty("mandatory")
        val mandatory: Boolean? = false,
        @JsonProperty("value")
        val value: String = ""
    )

    data class Aux(
        @JsonProperty("use_ticket_remind")
        val useTicketRemind: String = ""
    )
}