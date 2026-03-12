package com.dtech.timepadintegrationservice.model.entity.webhooks.order

import jakarta.persistence.*
import java.time.OffsetDateTime

@Entity
@Table(name = "webhook_order_ticket_types")
class WebhookOrderTicketTypeEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "ticket_type_id", unique = true)
    var ticketTypeId: Long = 0,

    @OneToMany(mappedBy = "ticketType", fetch = FetchType.LAZY)
    var tickets: MutableList<WebhookOrderTicketEntity> = mutableListOf(),

    @Column(name = "ticket_name")
    var ticketName: String = "",

    @Column(name = "description", length = 1000)
    var description: String = "",

    @Column(name = "buy_amount_min")
    var buyAmountMin: Int = 0,

    @Column(name = "buy_amount_max")
    var buyAmountMax: Int = 0,

    @Column(name = "price")
    var price: Double = 0.0,

    @Column(name = "is_promocode_locked")
    var isPromocodeLocked: Boolean = false,

    @Column(name = "remaining")
    var remaining: Int = 0,

    @Column(name = "sale_ends_at")
    var saleEndsAt: OffsetDateTime = OffsetDateTime.now(),

    @Column(name = "is_active")
    var isActive: Boolean = false,

    @Column(name = "ad_partner_profit")
    var adPartnerProfit: Double = 0.0,

    @Column(name = "send_personal_links")
    var sendPersonalLinks: Boolean = false,

    @Column(name = "status")
    var status: String = ""
)