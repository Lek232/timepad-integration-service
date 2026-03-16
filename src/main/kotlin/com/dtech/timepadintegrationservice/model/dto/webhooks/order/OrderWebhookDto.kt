package com.dtech.timepadintegrationservice.model.dto.webhooks.order

import com.dtech.timepadintegrationservice.model.dto.status.TicketStatus
import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import java.time.OffsetDateTime
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

@JsonIgnoreProperties(ignoreUnknown = true)
data class OrderWebhookDto(
    @JsonProperty("id")
    val id: Long,
    @JsonProperty("created_at")
    val createdAt: OffsetDateTime,
    @JsonProperty("status")
    val status: Status,
    @JsonProperty("mail")
    val mail: String,
    @JsonProperty("payment")
    val payment: Payment,
    @JsonProperty("tickets")
    val tickets: MutableList<Ticket>,
    @JsonProperty("answers")
    val answers: MutableMap<String, String> = mutableMapOf(),
    @JsonProperty("promocodes")
    val promocodes: MutableMap<String, String> = mutableMapOf(),
    @JsonProperty("event")
    val event: Event,
    @JsonProperty("referrer")
    val referrer: Referrer,
    @JsonProperty("meta")
    val meta: Meta? = null,
    @JsonProperty("subscribed_to_newsletter")
    val subscribedToNewsletter: Boolean,
    @JsonProperty("hook_generated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    val hookGeneratedAt: LocalDateTime,
    @JsonProperty("hook_guid")
    val hookGuid: String,
    @JsonProperty("hook_triggered_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSS")
    val hookTriggeredAt: LocalDateTime
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Meta(
        @JsonProperty("aux")
        val aux: Map<String, String>? = null
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Status(
        @JsonProperty("name")
        val name: TicketStatus = TicketStatus.NOT_AVAILABLE,
        @JsonProperty("title")
        val title: String = ""
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Payment(
        @JsonProperty("amount")
        val amount: Double = 0.0,
        @JsonProperty("discount")
        val discount: Double = 0.0,
        @JsonProperty("paid_at")
        val paidAt: OffsetDateTime? = null,
        @JsonProperty("payment_type")
        val paymentType: String = "",
        @JsonProperty("payment_link")
        val paymentLink: String = "",
        @JsonProperty("tax_rate")
        val taxRate: Double = 0.0,
        @JsonProperty("tax")
        val tax: Double = 0.0
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Ticket(
        @JsonProperty("id")
        val id: Long = 0,
        @JsonProperty("number")
        val number: String = "",
        @JsonProperty("price_nominal")
        val priceNominal: String = "",
        @JsonProperty("answers")
        val answers: MutableMap<String, String> = mutableMapOf(),
        @JsonProperty("ticket_type")
        val ticketType: TicketTypeDto = TicketTypeDto(),
        @JsonProperty("attendance")
        val attendance: MutableMap<String, String> = mutableMapOf(),
        @JsonProperty("place")
        val place: MutableMap<String, String> = mutableMapOf(),
        @JsonProperty("codes")
        val codes: Codes = Codes(),
        @JsonProperty("personal_link")
        val personalLink: Boolean = false
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Event(
        @JsonProperty("id")
        val id: Long = 0
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Referrer(
        @JsonProperty("campaign")
        val campaign: String = "",
        @JsonProperty("medium")
        val medium: String = "",
        @JsonProperty("source")
        val source: String = ""
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class TicketTypeDto(
        @JsonProperty("id")
        val id: Long = 0,
        @JsonProperty("name")
        val name: String = "",
        @JsonProperty("description")
        val description: String = "",
        @JsonProperty("buy_amount_min")
        val buyAmountMin: Int = 0,
        @JsonProperty("buy_amount_max")
        val buyAmountMax: Int = 0,
        @JsonProperty("price")
        val price: Double = 0.0,
        @JsonProperty("is_promocode_locked")
        val isPromocodeLocked: Boolean = false,
        @JsonProperty("remaining")
        val remaining: Int = 0,
        @JsonProperty("sale_ends_at")
        val saleEndsAt: OffsetDateTime = OffsetDateTime.now(),
        @JsonProperty("is_active")
        val isActive: Boolean = false,
        @JsonProperty("ad_partner_profit")
        val adPartnerProfit: Double = 0.0,
        @JsonProperty("send_personal_links")
        val sendPersonalLinks: Boolean = false,
        @JsonProperty("status")
        val status: String = ""
    )

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class Codes(
        @JsonProperty("ean13")
        val ean13: String = "",
        @JsonProperty("ean8")
        val ean8: String = "",
        @JsonProperty("printed_code")
        val printedCode: String = ""
    )

    val bookingRef: String?
        get() = meta?.aux?.get("booking_ref")
}