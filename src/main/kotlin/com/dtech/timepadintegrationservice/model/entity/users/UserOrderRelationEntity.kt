package com.dtech.timepadintegrationservice.model.entity.users

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "user_order_relation", indexes = [
        Index(name = "idx_user_order_relations_booking_ref", columnList = "bookingRef"),
        Index(name = "idx_user_order_relations_user_id", columnList = "userId")
])
class UserOrderRelationEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    @Column(name = "booking_ref", nullable = false, unique = true)
    var bookingRef: String = "",

    @Column(name = "user_id", nullable = false)
    var userId: Long = 0,

    @Column(name = "event_id", nullable = false)
    var eventId: Long = 0,

    @Column(name = "order_id", nullable = false)
    var orderId: Long = 0,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),
)