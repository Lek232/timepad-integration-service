package com.dtech.timepadintegrationservice.model.entity.local.order

import jakarta.persistence.CascadeType
import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Embeddable
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.MapKeyColumn
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import java.time.OffsetDateTime

@Entity
@Table(name = "local_order")
class OrderLocalEntity (

    @Id
    @Column(name = "order_id", nullable = false)
    var orderId: Long = 0,

    @Column(name = "created_at")
    var createdAt: OffsetDateTime = OffsetDateTime.now(),

    @Embedded
    var status: LocalStatus = LocalStatus(),

    @Column(name = "mail")
    var mail: String = "",

    @Embedded
    var payment: LocalPayment = LocalPayment(),

    @OneToMany(cascade = [CascadeType.ALL], fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "order_id")
    var tickets: MutableList<OrderTicketLocalEntity> = mutableListOf(),

    @ElementCollection
    @CollectionTable(name = "local_order_answers", joinColumns = [JoinColumn(name = "order_id")])
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "text")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(name = "local_order_promocodes", joinColumns = [JoinColumn(name = "order_id")])
    @Column(name = "promocode")
    var promocodes: MutableMap<String, String> = mutableMapOf(),

    @Embedded
    var event: LocalEvent = LocalEvent(),

    @Embedded
    var referrer: LocalReferrer = LocalReferrer(),

    @Column(name = "subscribed_to_newsletter")
    var subscribedToNewsletter: Boolean = false,

    @Column(name = "last_modified_date")
    var lastModifiedDate: OffsetDateTime = OffsetDateTime.now()
)

@Embeddable
data class LocalStatus(

    @Column(name = "status_name")
    var statusName: String = "",

    @Column(name = "status_title")
    var statusTitle: String = ""
)

@Embeddable
data class LocalPayment(

    @Column(name = "payment_amount")
    var paymentAmount: Double = 0.0
)

@Embeddable
data class LocalEvent(

    @Column(name = "event_id")
    var eventId: Long = 0
)

@Embeddable
data class LocalReferrer(

    @Column(name = "referrer_campaign")
    var referrerCampaign: String = "",

    @Column(name = "referrer_medium")
    var referrerMedium: String = "",

    @Column(name = "referrer_source")
    var referrerSource: String = ""
)
