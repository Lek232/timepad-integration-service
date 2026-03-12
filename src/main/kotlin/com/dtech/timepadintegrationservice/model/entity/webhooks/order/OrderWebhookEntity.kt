package com.dtech.timepadintegrationservice.model.entity.webhooks.order

import jakarta.persistence.*
import java.time.LocalDateTime
import java.time.OffsetDateTime

@Entity
@Table(name = "webhook_order")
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

    @Embedded
    var status: WebhookStatus = WebhookStatus(),

    @Column(name = "mail")
    var mail: String = "",

    @Embedded
    var payment: WebhookPayment = WebhookPayment(),

    @OneToMany(cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "order_webhook_guid")
    var tickets: MutableList<WebhookOrderTicketEntity> = mutableListOf(),

    @ElementCollection
    @CollectionTable(name = "Webhook_order_answers", joinColumns = [JoinColumn(name = "order_id")])
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "text")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(name = "Webhook_order_promocodes", joinColumns = [JoinColumn(name = "order_id")])
    @Column(name = "promocode")
    var promocodes: MutableMap<String, String> = mutableMapOf(),

    @Embedded
    var event: WebhookEvent = WebhookEvent(),

    @Embedded
    var referrer: WebhookReferrer = WebhookReferrer(),

    @Column(name = "subscribed_to_newsletter")
    var subscribedToNewsletter: Boolean = false,

    @Column(name = "last_modified_date")
    var lastModifiedDate: OffsetDateTime = OffsetDateTime.now()
){
    fun addTicket(ticket: WebhookOrderTicketEntity) {
        tickets.add(ticket)
        ticket.order = this
        ticket.orderWebhookGuid = this.hookGuid
    }
}

@Embeddable
data class WebhookStatus(

    @Column(name = "status_name")
    var statusName: String = "",

    @Column(name = "status_title")
    var statusTitle: String = ""
)

@Embeddable
data class WebhookPayment(

    @Column(name = "payment_amount")
    var paymentAmount: Double = 0.0
)

@Embeddable
data class WebhookEvent(

    @Column(name = "event_id")
    var eventId: Long = 0
)

@Embeddable
data class WebhookReferrer(

    @Column(name = "referrer_campaign")
    var referrerCampaign: String = "",

    @Column(name = "referrer_medium")
    var referrerMedium: String = "",

    @Column(name = "referrer_source")
    var referrerSource: String = ""
)
