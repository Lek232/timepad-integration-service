package com.dtech.timepadintegrationservice.model.entity.local.order

import com.dtech.timepadintegrationservice.model.dto.status.OrderStatus
import jakarta.persistence.*
import java.time.OffsetDateTime

@Entity
@Table(name = "local_orders", indexes = [
    Index(name = "idx_local_orders_order_id", columnList = "order_id"),
    Index(name = "idx_local_orders_event_id", columnList = "event_id"),
])
data class LocalOrderEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(name = "order_id", nullable = false, unique = true)
    val orderId: Long,

    @Column(name = "created_at", nullable = false)
    val createdAt: OffsetDateTime,

    @Column(name = "status_name")
    @Enumerated(EnumType.STRING)
    val statusName: OrderStatus,

    @Column(name = "status_title")
    val statusTitle: String,

    @Column(name = "mail", nullable = false)
    val mail: String,

    @Column(name = "payment_amount")
    val paymentAmount: Double,

    @Column(name = "payment_link")
    val paymentLink: String?,

    @Column(name = "event_id")
    val eventId: Long,

    @Column(name = "booking_ref")
    val bookingRef: String?,

    @Column(name = "referrer_campaign")
    val referrerCampaign: String,

    @Column(name = "referrer_medium")
    val referrerMedium: String,

    @Column(name = "referrer_source")
    val referrerSource: String,

    @Column(name = "subscribed_to_newsletter")
    val subscribedToNewsletter: Boolean,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    val tickets: MutableList<LocalOrderTicketEntity>,

    @ElementCollection
    @CollectionTable(
        name = "local_order_answers",
        joinColumns = [JoinColumn(name = "order_id")],
        indexes = [Index(name = "idx_local_order_answers_order_id", columnList = "order_id")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    val answers: MutableMap<String, String>,

    @ElementCollection
    @CollectionTable(
        name = "local_order_promocodes",
        joinColumns = [JoinColumn(name = "order_id")],
        indexes = [Index(name = "idx_local_order_promocodes_order_id", columnList = "order_id")]
    )
    @MapKeyColumn(name = "promocode_key")
    @Column(name = "promocode_value", columnDefinition = "TEXT")
    val promocodes: MutableMap<String, String>
){
    constructor(
        orderId: Long,
        createdAt: OffsetDateTime,
        statusName: OrderStatus,
        statusTitle: String,
        mail: String,
        paymentAmount: Double,
        paymentLink: String?,
        eventId: Long,
        bookingRef: String?,
        referrerCampaign: String,
        referrerMedium: String,
        referrerSource: String,
        subscribedToNewsletter: Boolean,
        tickets: MutableList<LocalOrderTicketEntity>,
        answers: MutableMap<String, String>,
        promocodes: MutableMap<String, String>
    ) : this(
        id = 0,
        orderId = orderId,
        createdAt = createdAt,
        statusName = statusName,
        statusTitle = statusTitle,
        mail = mail,
        paymentAmount = paymentAmount,
        paymentLink = paymentLink,
        eventId = eventId,
        bookingRef = bookingRef,
        referrerCampaign = referrerCampaign,
        referrerMedium = referrerMedium,
        referrerSource = referrerSource,
        subscribedToNewsletter = subscribedToNewsletter,
        tickets = tickets,
        answers = answers,
        promocodes = promocodes
    )
}