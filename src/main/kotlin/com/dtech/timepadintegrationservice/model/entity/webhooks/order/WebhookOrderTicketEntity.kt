package com.dtech.timepadintegrationservice.model.entity.webhooks.order

import jakarta.persistence.*
import java.time.OffsetDateTime

@Entity
@Table(name = "webhook_order_tickets", indexes = [
    Index(name = "idx_webhook_ticket_id", columnList = "ticket_id"),
    Index(name = "idx_webhook_order_tickets_guid", columnList = "order_hook_guid")
])
class WebhookOrderTicketEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "ticket_id", nullable = false)
    var ticketId: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_hook_guid", referencedColumnName = "hook_guid")
    var order: OrderWebhookEntity? = null,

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

    @Column(name = "ticket_type_status")
    var ticketTypeStatus: String = "",

    @Column(name = "code_ean13")
    var codeEan13: String = "",

    @Column(name = "code_ean8")
    var codeEan8: String = "",

    @Column(name = "code_printed")
    var codePrinted: String = "",

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_ticket_answers",
        joinColumns = [JoinColumn(name = "ticket_entity_id", referencedColumnName = "id")],
        indexes = [Index(name = "idx_webhook_order_ticket_answers_id", columnList = "ticket_entity_id")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_ticket_attendance",
        joinColumns = [JoinColumn(name = "ticket_entity_id", referencedColumnName = "id")],
        indexes = [Index(name = "idx_webhook_order_ticket_attendance_id", columnList = "ticket_entity_id")]
    )
    @MapKeyColumn(name = "attendance_key")
    @Column(name = "attendance_value", columnDefinition = "TEXT")
    var attendance: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_ticket_place",
        joinColumns = [JoinColumn(name = "ticket_entity_id", referencedColumnName = "id")],
        indexes = [Index(name = "idx_webhook_order_ticket_place_id", columnList = "ticket_entity_id")]
    )
    @MapKeyColumn(name = "place_key")
    @Column(name = "place_value", columnDefinition = "TEXT")
    var place: MutableMap<String, String> = mutableMapOf()
)