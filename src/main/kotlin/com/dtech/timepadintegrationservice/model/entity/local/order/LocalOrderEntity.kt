package com.dtech.timepadintegrationservice.model.entity.local.order

import com.dtech.timepadintegrationservice.model.dto.status.OrderStatus
import jakarta.persistence.*
import java.time.OffsetDateTime

@Entity
@Table(name = "local_orders", indexes = [
    Index(name = "idx_local_orders_order_id", columnList = "order_id"),
    Index(name = "idx_local_orders_event_id", columnList = "event_id"),
])
class LocalOrderEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "order_id", nullable = false, unique = true)
    var orderId: Long = 0,

    @Column(name = "created_at", nullable = false)
    var createdAt: OffsetDateTime = OffsetDateTime.now(),

    @Column(name = "status_name")
    @Enumerated(EnumType.STRING)
    var statusName: OrderStatus = OrderStatus.NOT_AVAILABLE,

    @Column(name = "status_title")
    var statusTitle: String = "",

    @Column(name = "mail", nullable = false)
    var mail: String = "",

    @Column(name = "payment_amount")
    var paymentAmount: Double = 0.0,

    @Column(name = "payment_link")
    var paymentLink: String? = null,

    @Column(name = "event_id")
    var eventId: Long = 0,

    @Column(name = "booking_ref")
    var bookingRef: String? = null,

    @Column(name = "referrer_campaign")
    var referrerCampaign: String = "",

    @Column(name = "referrer_medium")
    var referrerMedium: String = "",

    @Column(name = "referrer_source")
    var referrerSource: String = "",

    @Column(name = "subscribed_to_newsletter")
    var subscribedToNewsletter: Boolean = false,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    var tickets: MutableList<LocalOrderTicketEntity> = mutableListOf(),

    @ElementCollection
    @CollectionTable(
        name = "local_order_answers",
        joinColumns = [JoinColumn(name = "order_id")],
        indexes = [Index(name = "idx_local_order_answers_order_id", columnList = "order_id")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "local_order_promocodes",
        joinColumns = [JoinColumn(name = "order_id")],
        indexes = [Index(name = "idx_local_order_promocodes_order_id", columnList = "order_id")]
    )
    @MapKeyColumn(name = "promocode_key")
    @Column(name = "promocode_value", columnDefinition = "TEXT")
    var promocodes: MutableMap<String, String> = mutableMapOf()
)