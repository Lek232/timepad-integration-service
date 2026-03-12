package com.dtech.timepadintegrationservice.model.entity.webhooks.order

import jakarta.persistence.*

@Entity
@Table(name = "webhook_order_tickets")
class WebhookOrderTicketEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "ticket_id")
    var ticketId: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_webhook_guid", insertable = false, updatable = false)
    var order: OrderWebhookEntity? = null,

    @Column(name = "order_webhook_guid")
    var orderWebhookGuid: String = "",

    @Column(name = "number")
    var number: String = "",

    @Column(name = "price_nominal")
    var priceNominal: String = "",

    @ElementCollection
    @CollectionTable(name = "local_order_ticket_answers", joinColumns = [JoinColumn(name = "ticket_id")])
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "text")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ticket_type_id")
    var ticketType: WebhookOrderTicketTypeEntity? = null,

    @ElementCollection
    @CollectionTable(name = "local_order_ticket_attendance", joinColumns = [JoinColumn(name = "ticket_id")])
    @MapKeyColumn(name = "attendance_key")
    @Column(name = "attendance_value", columnDefinition = "text")
    var attendance: MutableMap<String, String> = mutableMapOf(),

    @ElementCollection
    @CollectionTable(name = "local_order_ticket_place", joinColumns = [JoinColumn(name = "ticket_id")])
    @MapKeyColumn(name = "place_key")
    @Column(name = "place_value", columnDefinition = "text")
    var place: MutableMap<String, String> = mutableMapOf(),

    @Embedded
    var codes: WebhookTicketCodes = WebhookTicketCodes(),

    @Column(name = "personal_link")
    var personalLink: Boolean = false
)

@Embeddable
data class WebhookTicketCodes(

    @Column(name = "ean13")
    var ean13: String = "",

    @Column(name = "ean8")
    var ean8: String = "",

    @Column(name = "printed_code")
    var printedCode: String = ""
)