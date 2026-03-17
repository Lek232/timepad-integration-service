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
class LocalOrderTicketEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "ticket_id", nullable = false)
    var ticketId: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", referencedColumnName = "order_id", nullable = false)
    var order: LocalOrderEntity,

    @Column(name = "number")
    var number: String = "",

    @Column(name = "price_nominal")
    var priceNominal: String = "",

    @Column(name = "personal_link")
    var personalLink: Boolean = false,

    @Column(name = "ticket_type_id")
    var ticketTypeId: Long = 0,

    @Column(name = "ticket_type_name")
    var ticketTypeName: String = "",

    @Column(name = "ticket_type_description", length = 1000)
    var ticketTypeDescription: String = "",

    @Column(name = "ticket_type_price")
    var ticketTypePrice: Double = 0.0,

    @Column(name = "ticket_type_status")
    var ticketTypeStatus: String = "",

    @Column(name = "ticket_type_buy_amount_min")
    var ticketTypeBuyAmountMin: Int = 0,

    @Column(name = "ticket_type_buy_amount_max")
    var ticketTypeBuyAmountMax: Int = 0,

    @Column(name = "ticket_type_is_promocode_locked")
    var ticketTypeIsPromocodeLocked: Boolean = false,

    @Column(name = "ticket_type_remaining")
    var ticketTypeRemaining: Int = 0,

    @Column(name = "ticket_type_sale_ends_at")
    var ticketTypeSaleEndsAt: OffsetDateTime? = null,

    @Column(name = "ticket_type_is_active")
    var ticketTypeIsActive: Boolean = false,

    @Column(name = "ticket_type_ad_partner_profit")
    var ticketTypeAdPartnerProfit: Double = 0.0,

    @Column(name = "ticket_type_send_personal_links")
    var ticketTypeSendPersonalLinks: Boolean = false,

    @Column(name = "code_ean13")
    var codeEan13: String = "",

    @Column(name = "code_ean8")
    var codeEan8: String = "",

    @Column(name = "code_printed")
    var codePrinted: String = "",

    @ElementCollection
    @CollectionTable(
        name = "local_ticket_answers",
        joinColumns = [JoinColumn(name = "ticket_id", referencedColumnName = "ticket_id")],
        indexes = [Index(name = "idx_local_ticket_answers_ticket_id", columnList = "ticket_id")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "local_ticket_attendance",
        joinColumns = [JoinColumn(name = "ticket_id", referencedColumnName = "ticket_id")],
        indexes = [Index(name = "idx_local_ticket_attendance_ticket_id", columnList = "ticket_id")]
    )
    @MapKeyColumn(name = "attendance_key")
    @Column(name = "attendance_value", columnDefinition = "TEXT")
    var attendance: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "local_ticket_place",
        joinColumns = [JoinColumn(name = "ticket_id", referencedColumnName = "ticket_id")],
        indexes = [Index(name = "idx_local_ticket_place_ticket_id", columnList = "ticket_id")]
    )
    @MapKeyColumn(name = "place_key")
    @Column(name = "place_value", columnDefinition = "TEXT")
    var place: MutableMap<String, String> = mutableMapOf()
){
    fun copyForOrder(newOrder: LocalOrderEntity): LocalOrderTicketEntity {
        val originalTicket = this
        return LocalOrderTicketEntity(
            order = newOrder,
            ticketId = originalTicket.ticketId,
            number = originalTicket.number,
            priceNominal = originalTicket.priceNominal,
            personalLink = originalTicket.personalLink,
            ticketTypeId = originalTicket.ticketTypeId,
            ticketTypeName = originalTicket.ticketTypeName,
            ticketTypeDescription = originalTicket.ticketTypeDescription,
            ticketTypePrice = originalTicket.ticketTypePrice,
            ticketTypeStatus = originalTicket.ticketTypeStatus,
            ticketTypeBuyAmountMin = originalTicket.ticketTypeBuyAmountMin,
            ticketTypeBuyAmountMax = originalTicket.ticketTypeBuyAmountMax,
            ticketTypeIsPromocodeLocked = originalTicket.ticketTypeIsPromocodeLocked,
            ticketTypeRemaining = originalTicket.ticketTypeRemaining,
            ticketTypeSaleEndsAt = originalTicket.ticketTypeSaleEndsAt,
            ticketTypeIsActive = originalTicket.ticketTypeIsActive,
            ticketTypeAdPartnerProfit = originalTicket.ticketTypeAdPartnerProfit,
            ticketTypeSendPersonalLinks = originalTicket.ticketTypeSendPersonalLinks,
            codeEan13 = originalTicket.codeEan13,
            codeEan8 = originalTicket.codeEan8,
            codePrinted = originalTicket.codePrinted
        ).apply {
            this.answers.putAll(originalTicket.answers)
            this.attendance.putAll(originalTicket.attendance)
            this.place.putAll(originalTicket.place)
        }
    }
}