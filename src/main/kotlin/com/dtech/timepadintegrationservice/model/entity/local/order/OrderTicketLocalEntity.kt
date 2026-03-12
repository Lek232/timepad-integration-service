package com.dtech.timepadintegrationservice.model.entity.local.order

import jakarta.persistence.*

@Entity
@Table(name = "local_order_tickets")
class OrderTicketLocalEntity(

    @Id
    @Column(name = "ticket_id")
    var ticketId: Long = 0,

    @Column(name = "number")
    var number: String = "",

    @Column(name = "price_nominal")
    var priceNominal: String = "",

    @ElementCollection
    @CollectionTable(name = "local_order_ticket_answers", joinColumns = [JoinColumn(name = "ticket_id")])
    @MapKeyColumn(name = "answer_key")
    @Column(name = "answer_value", columnDefinition = "text")
    var answers: MutableMap<String, String> = mutableMapOf(),

    @ManyToOne(cascade = [CascadeType.PERSIST, CascadeType.MERGE], fetch = FetchType.EAGER)
    @JoinColumn(name = "ticket_type_id")
    var ticketType: OrderTicketTypeLocalEntity = OrderTicketTypeLocalEntity(),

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
    var codes: Codes = Codes(),

    @Column(name = "personal_link")
    var personalLink: Boolean = false
)

@Embeddable
data class Codes(

    @Column(name = "ean13")
    var ean13: String = "",

    @Column(name = "ean8")
    var ean8: String = "",

    @Column(name = "printed_code")
    var printedCode: String = ""
)