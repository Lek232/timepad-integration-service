package com.dtech.timepadintegrationservice.model.entity.webhooks.ticket

import jakarta.persistence.*

@Entity
@Table(name = "webhook_tickets_answers", indexes = [
    Index(name = "idx_webhook_tickets_answers_ticket_guid", columnList = "ticket_hook_guid")
    ])
class TicketWebhookAnswerEntity(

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
    @JoinColumn(name = "ticket_hook_guid", referencedColumnName = "hook_guid")
    var ticketWebhook: TicketWebhookEntity? = null
)