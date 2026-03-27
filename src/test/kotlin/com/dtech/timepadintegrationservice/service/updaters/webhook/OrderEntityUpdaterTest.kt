package com.dtech.timepadintegrationservice.service.updaters.webhook

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import org.instancio.Instancio
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test


class OrderEntityUpdaterTest {

    private lateinit var updater: OrderEntityUpdater

    @BeforeEach
    fun setUp() {
        updater = OrderEntityUpdater()
    }

    @Test
    fun `should update all fields correctly`() {

        val existing = Instancio.create(OrderWebhookEntity::class.java)
        val new = Instancio.create(OrderWebhookEntity::class.java)

        val updated = updater.update(existing, new)

        assertEquals(new.hookGeneratedAt, updated.hookGeneratedAt)
        assertEquals(new.hookTriggeredAt, updated.hookTriggeredAt)
        assertEquals(new.createdAt, updated.createdAt)
        assertEquals(new.statusName, updated.statusName)
        assertEquals(new.statusTitle, updated.statusTitle)
        assertEquals(new.mail, updated.mail)
        assertEquals(new.paymentAmount, updated.paymentAmount)
        assertEquals(new.paymentLink, updated.paymentLink)
        assertEquals(new.eventId, updated.eventId)
        assertEquals(new.bookingRef, updated.bookingRef)
        assertEquals(new.referrerCampaign, updated.referrerCampaign)
        assertEquals(new.referrerMedium, updated.referrerMedium)
        assertEquals(new.referrerSource, updated.referrerSource)
        assertEquals(new.subscribedToNewsletter, updated.subscribedToNewsletter)
        assertEquals(new.answers, updated.answers)
        assertEquals(new.promocodes, updated.promocodes)
    }
}