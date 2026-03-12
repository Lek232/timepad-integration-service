package com.dtech.timepadintegrationservice.model.entity.local.ticket

import jakarta.persistence.*

@Entity
@Table(name = "local_ticket_answers")
class TicketLocalAnswerEntity(

    @Id
    @Column(name = "id")
    @GeneratedValue(GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "ticket_question_id")
    var ticketQuestionId: Long = 0,

    @Column(name = "question_type")
    var questionType: String = "",

    @Column(name = "question_name")
    var questionName: String = "",

    @Column(name = "mandatory")
    var mandatory: Boolean? = null,

    @Column(name = "question_value")
    var questionValue: String = "",

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    var ticketWebhook: TicketLocalEntity? = null
)