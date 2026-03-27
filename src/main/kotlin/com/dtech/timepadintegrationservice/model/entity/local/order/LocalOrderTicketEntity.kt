package com.dtech.timepadintegrationservice.model.entity.local.order

import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapKeyColumn
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "local_tickets", indexes = [
    Index(name = "idx_local_order_tickets_ticket_id", columnList = "ticket_id"),
    Index(name = "idx_local_order_tickets_order_id", columnList = "order_id"),
])
data class LocalOrderTicketEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(name = "ticket_id", nullable = false)
    val ticketId: Long,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", referencedColumnName = "order_id", nullable = false)
    val order: LocalOrderEntity?,

    @Column(name = "number")
    val number: String,

    @Column(name = "price_nominal")
    val priceNominal: String,

    @Column(name = "personal_link")
    val personalLink: Boolean,

    @Column(name = "ticket_type_id")
    val ticketTypeId: Long,

    @Column(name = "ticket_type_name")
    val ticketTypeName: String,

    @Column(name = "ticket_type_description", length = 1000)
    val ticketTypeDescription: String,

    @Column(name = "ticket_type_price")
    val ticketTypePrice: Double,

    @Column(name = "ticket_type_status")
    val ticketTypeStatus: String,

    @Column(name = "ticket_type_buy_amount_min")
    val ticketTypeBuyAmountMin: Int,

    @Column(name = "ticket_type_buy_amount_max")
    val ticketTypeBuyAmountMax: Int,

    @Column(name = "ticket_type_is_promocode_locked")
    val ticketTypeIsPromocodeLocked: Boolean,

    @Column(name = "ticket_type_remaining")
    val ticketTypeRemaining: Int,

    @Column(name = "ticket_type_sale_ends_at")
    val ticketTypeSaleEndsAt: OffsetDateTime?,

    @Column(name = "ticket_type_is_active")
    val ticketTypeIsActive: Boolean,

    @Column(name = "ticket_type_ad_partner_profit")
    val ticketTypeAdPartnerProfit: Double,

    @Column(name = "ticket_type_send_personal_links")
    val ticketTypeSendPersonalLinks: Boolean,

    @Column(name = "code_ean13")
    val codeEan13: String,

    @Column(name = "code_ean8")
    val codeEan8: String,

    @Column(name = "code_printed")
    val codePrinted: String,

    @ElementCollection
    @CollectionTable(
        name = "local_ticket_answers",
        joinColumns = [JoinColumn(name = "ticket_id", referencedColumnName = "ticket_id")],
        indexes = [Index(name = "idx_local_ticket_answers_ticket_id", columnList = "ticket_id")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    val answers: MutableMap<String, String>,

    @ElementCollection
    @CollectionTable(
        name = "local_ticket_attendance",
        joinColumns = [JoinColumn(name = "ticket_id", referencedColumnName = "ticket_id")],
        indexes = [Index(name = "idx_local_ticket_attendance_ticket_id", columnList = "ticket_id")]
    )
    @MapKeyColumn(name = "attendance_key")
    @Column(name = "attendance_value", columnDefinition = "TEXT")
    val attendance: MutableMap<String, String>,

    @ElementCollection
    @CollectionTable(
        name = "local_ticket_place",
        joinColumns = [JoinColumn(name = "ticket_id", referencedColumnName = "ticket_id")],
        indexes = [Index(name = "idx_local_ticket_place_ticket_id", columnList = "ticket_id")]
    )
    @MapKeyColumn(name = "place_key")
    @Column(name = "place_value", columnDefinition = "TEXT")
    val place: MutableMap<String, String>
){
    constructor(
        ticketId: Long,
        order: LocalOrderEntity?,
        number: String,
        priceNominal: String,
        personalLink: Boolean,
        ticketTypeId: Long,
        ticketTypeName: String,
        ticketTypeDescription: String,
        ticketTypePrice: Double,
        ticketTypeStatus: String,
        ticketTypeBuyAmountMin: Int,
        ticketTypeBuyAmountMax: Int,
        ticketTypeIsPromocodeLocked: Boolean,
        ticketTypeRemaining: Int,
        ticketTypeSaleEndsAt: OffsetDateTime?,
        ticketTypeIsActive: Boolean,
        ticketTypeAdPartnerProfit: Double,
        ticketTypeSendPersonalLinks: Boolean,
        codeEan13: String,
        codeEan8: String,
        codePrinted: String,
        answers: MutableMap<String, String>,
        attendance: MutableMap<String, String>,
        place: MutableMap<String, String>
    ) : this(
        id = 0,
        ticketId = ticketId,
        order = order,
        number = number,
        priceNominal = priceNominal,
        personalLink = personalLink,
        ticketTypeId = ticketTypeId,
        ticketTypeName = ticketTypeName,
        ticketTypeDescription = ticketTypeDescription,
        ticketTypePrice = ticketTypePrice,
        ticketTypeStatus = ticketTypeStatus,
        ticketTypeBuyAmountMin = ticketTypeBuyAmountMin,
        ticketTypeBuyAmountMax = ticketTypeBuyAmountMax,
        ticketTypeIsPromocodeLocked = ticketTypeIsPromocodeLocked,
        ticketTypeRemaining = ticketTypeRemaining,
        ticketTypeSaleEndsAt = ticketTypeSaleEndsAt,
        ticketTypeIsActive = ticketTypeIsActive,
        ticketTypeAdPartnerProfit = ticketTypeAdPartnerProfit,
        ticketTypeSendPersonalLinks = ticketTypeSendPersonalLinks,
        codeEan13 = codeEan13,
        codeEan8 = codeEan8,
        codePrinted = codePrinted,
        answers = answers,
        attendance = attendance,
        place = place
    )
}