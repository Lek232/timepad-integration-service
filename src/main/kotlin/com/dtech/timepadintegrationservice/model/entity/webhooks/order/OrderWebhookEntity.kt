package com.dtech.timepadintegrationservice.model.entity.webhooks.order

import com.dtech.timepadintegrationservice.model.dto.status.OrderStatus
import jakarta.persistence.*
import java.time.LocalDateTime
import java.time.OffsetDateTime

@Entity
@Table(name = "webhook_order", indexes = [
    Index(name = "idx_webhook_order_hook_guid", columnList = "hook_guid"),
    Index(name = "idx_order_id_hook_triggered_at", columnList = "order_id, hook_triggered_at DESC"),
])
class OrderWebhookEntity(

    @Id
    @Column(name = "hook_guid", unique = true)
    var hookGuid: String = "",

    @Column(name = "hook_generated_at")
    var hookGeneratedAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "hook_triggered_at")
    var hookTriggeredAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "created_at")
    var createdAt: OffsetDateTime = OffsetDateTime.now(),

    @Column(name = "order_id")
    var orderId: Long = 0,

    @Column(name = "status_name")
    @Enumerated(EnumType.STRING)
    var statusName: OrderStatus = OrderStatus.NOT_AVAILABLE,

    @Column(name = "status_title")
    var statusTitle: String = "",

    @Column(name = "mail")
    var mail: String = "",

    @Column(name = "payment_amount")
    var paymentAmount: Double = 0.0,

    @Column(name = "payment_link")
    var paymentLink: String? = null,

    @Column(name = "event_id")
    var eventId: Long = 0,

    @Column(name = "referrer_campaign")
    var referrerCampaign: String = "",

    @Column(name = "referrer_medium")
    var referrerMedium: String = "",

    @Column(name = "referrer_source")
    var referrerSource: String = "",

    @Column(name = "subscribed_to_newsletter")
    var subscribedToNewsletter: Boolean = false,

    @Column(name = "last_modified_date")
    var lastModifiedDate: OffsetDateTime = OffsetDateTime.now(),

    @Column(name = "booking_ref")
    var bookingRef: String? = null,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    var tickets: MutableList<WebhookOrderTicketEntity> = mutableListOf(),

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_answers",
        joinColumns = [JoinColumn(name = "order_hook_guid", referencedColumnName = "hook_guid")],
        indexes = [Index(name = "idx_webhook_order_answers_guid", columnList = "order_hook_guid")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_promocodes",
        joinColumns = [JoinColumn(name = "order_hook_guid", referencedColumnName = "hook_guid")],
        indexes = [Index(name = "idx_webhook_order_promocodes_guid", columnList = "order_hook_guid")]
    )
    @MapKeyColumn(name = "promocode_key")
    @Column(name = "promocode_value", columnDefinition = "TEXT")
    var promocodes: MutableMap<String, String> = mutableMapOf()
)