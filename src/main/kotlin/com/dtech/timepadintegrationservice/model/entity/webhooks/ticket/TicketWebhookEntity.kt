package com.dtech.timepadintegrationservice.model.entity.webhooks.ticket

import jakarta.persistence.*
import java.time.LocalDateTime
import java.time.OffsetDateTime

@Entity
@Table(name = "webhooks_tickets", indexes = [
    Index(name = "idx_webhooks_tickets_hook_guid", columnList = "hook_guid"),
])
class TicketWebhookEntity(

    @Id
    @Column(name = "hook_guid", unique = true)
    var hookGuid: String = "",

    @Column(name = "hook_generated_at")
    var hookGeneratedAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "hook_triggered_at")
    var hookTriggeredAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "ticket_id")
    var ticketId: String = "",

    @Column(name = "event_id")
    var eventId: Long = 0,

    @Column(name = "organization_id")
    var organizationId: Long = 0,

    @Column(name = "order_id")
    var orderId: Long = 0,

    @Column(name = "reg_date")
    var regDate: LocalDateTime = LocalDateTime.now(),

    @Column(name = "reg_id")
    var regId: Long = 0,

    @Column(name = "status")
    var status: String = "",

    @Column(name = "status_raw")
    var statusRaw: String = "",

    @Column(name = "email")
    var email: String = "",

    @Column(name = "surname")
    var surname: String = "",

    @Column(name = "name")
    var name: String = "",

    @Column(name = "attended")
    var attended: Boolean = false,

    @Column(name = "code")
    var code: String = "",

    @Column(name = "barcode")
    var barcode: String = "",

    @Column(name = "price_nominal")
    var priceNominal: String = "",

    @Column(name = "amount")
    var amount: Double? = 0.0,

    @OneToMany(mappedBy = "ticketWebhook",
        cascade = [CascadeType.ALL],
        fetch = FetchType.LAZY,
        orphanRemoval = true)
    var answers: MutableList<TicketWebhookAnswerEntity> = mutableListOf(),

    @Embedded
    var aux: WebhookTicketAux = WebhookTicketAux(),

    @Column(name = "org_name")
    var orgName: String = "",

    @Column(name = "event_name")
    var eventName: String = "",

    @Column(name = "event_city")
    var eventCity: String = "",

    @Column(name = "event_place")
    var eventPlace: String = "",

    @Column(name = "created_date", updatable = false)
    var createdDate: OffsetDateTime = OffsetDateTime.now(),

    @Column(name = "last_modified_date")
    var lastModifiedDate: OffsetDateTime = OffsetDateTime.now()
)

@Embeddable
data class WebhookTicketAux(

    @Column(name = "use_ticket_remind")
    var useTicketRemind: String = ""
)