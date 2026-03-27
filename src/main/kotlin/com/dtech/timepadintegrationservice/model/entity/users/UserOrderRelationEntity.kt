package com.dtech.timepadintegrationservice.model.entity.users

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "user_order_relation", indexes = [
        Index(name = "idx_user_order_relations_booking_ref", columnList = "bookingRef"),
        Index(name = "idx_user_order_relations_user_id", columnList = "userId")
])
data class UserOrderRelationEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long,

    @Column(name = "booking_ref", nullable = false, unique = true)
    val bookingRef: String,

    @Column(name = "user_id", nullable = false)
    val userId: Long,

    @Column(name = "event_id", nullable = false)
    val eventId: Long,

    @Column(name = "order_id", )
    val orderId: Long?,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime,
){
    constructor(
        bookingRef: String,
        userId: Long,
        eventId: Long,
    ) : this(
        bookingRef = bookingRef,
        userId = userId,
        eventId = eventId,
        createdAt = LocalDateTime.now(),
        id = 0,
        orderId = null,
    )
}