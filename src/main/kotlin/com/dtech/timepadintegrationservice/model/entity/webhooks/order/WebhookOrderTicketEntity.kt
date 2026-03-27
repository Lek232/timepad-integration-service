package com.dtech.timepadintegrationservice.model.entity.webhooks.order

import jakarta.persistence.*
import java.time.OffsetDateTime

@Entity
@Table(name = "webhook_order_tickets", indexes = [
    Index(name = "idx_webhook_ticket_id", columnList = "ticket_id"),
    Index(name = "idx_webhook_order_tickets_guid", columnList = "order_hook_guid")
])
data class WebhookOrderTicketEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(name = "ticket_id", nullable = false)
    val ticketId: Long,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_hook_guid", referencedColumnName = "hook_guid")
    val order: OrderWebhookEntity?,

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

    @Column(name = "ticket_type_status")
    val ticketTypeStatus: String,

    @Column(name = "code_ean13")
    val codeEan13: String,

    @Column(name = "code_ean8")
    val codeEan8: String,

    @Column(name = "code_printed")
    val codePrinted: String,

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_ticket_answers",
        joinColumns = [JoinColumn(name = "ticket_entity_id", referencedColumnName = "id")],
        indexes = [Index(name = "idx_webhook_order_ticket_answers_id", columnList = "ticket_entity_id")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    val answers: MutableMap<String, String>,

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_ticket_attendance",
        joinColumns = [JoinColumn(name = "ticket_entity_id", referencedColumnName = "id")],
        indexes = [Index(name = "idx_webhook_order_ticket_attendance_id", columnList = "ticket_entity_id")]
    )
    @MapKeyColumn(name = "attendance_key")
    @Column(name = "attendance_value", columnDefinition = "TEXT")
    val attendance: MutableMap<String, String>,

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_ticket_place",
        joinColumns = [JoinColumn(name = "ticket_entity_id", referencedColumnName = "id")],
        indexes = [Index(name = "idx_webhook_order_ticket_place_id", columnList = "ticket_entity_id")]
    )
    @MapKeyColumn(name = "place_key")
    @Column(name = "place_value", columnDefinition = "TEXT")
    val place: MutableMap<String, String>
)