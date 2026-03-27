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
data class OrderWebhookEntity(

    @Id
    @Column(name = "hook_guid", unique = true)
    val hookGuid: String,

    @Column(name = "hook_generated_at")
    val hookGeneratedAt: LocalDateTime,

    @Column(name = "hook_triggered_at")
    val hookTriggeredAt: LocalDateTime,

    @Column(name = "created_at")
    val createdAt: OffsetDateTime,

    @Column(name = "order_id")
    val orderId: Long,

    @Column(name = "status_name")
    @Enumerated(EnumType.STRING)
    val statusName: OrderStatus,

    @Column(name = "status_title")
    val statusTitle: String,

    @Column(name = "mail")
    val mail: String,

    @Column(name = "payment_amount")
    val paymentAmount: Double,

    @Column(name = "payment_link")
    val paymentLink: String?,

    @Column(name = "event_id")
    val eventId: Long,

    @Column(name = "referrer_campaign")
    val referrerCampaign: String,

    @Column(name = "referrer_medium")
    val referrerMedium: String,

    @Column(name = "referrer_source")
    val referrerSource: String,

    @Column(name = "subscribed_to_newsletter")
    val subscribedToNewsletter: Boolean,

    @Column(name = "last_modified_date")
    val lastModifiedDate: OffsetDateTime,

    @Column(name = "booking_ref")
    val bookingRef: String?,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    val tickets: MutableList<WebhookOrderTicketEntity>,

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_answers",
        joinColumns = [JoinColumn(name = "order_hook_guid", referencedColumnName = "hook_guid")],
        indexes = [Index(name = "idx_webhook_order_answers_guid", columnList = "order_hook_guid")]
    )
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "TEXT")
    val answers: MutableMap<String, String>,

    @ElementCollection
    @CollectionTable(
        name = "webhook_order_promocodes",
        joinColumns = [JoinColumn(name = "order_hook_guid", referencedColumnName = "hook_guid")],
        indexes = [Index(name = "idx_webhook_order_promocodes_guid", columnList = "order_hook_guid")]
    )
    @MapKeyColumn(name = "promocode_key")
    @Column(name = "promocode_value", columnDefinition = "TEXT")
    val promocodes: MutableMap<String, String>
)