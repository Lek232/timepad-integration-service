package com.dtech.timepadintegrationservice.service.updaters.local

import com.dtech.timepadintegrationservice.model.dto.status.OrderStatus
import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderEntity
import org.instancio.Instancio
import org.instancio.Select.field
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.slf4j.LoggerFactory

class LocalOrderEntityUpdaterTest {
    private lateinit var updater: LocalOrderEntityUpdater

    @BeforeEach
    fun setUp() {
        val log = LoggerFactory.getLogger(LocalOrderEntityUpdater::class.java)
        updater = LocalOrderEntityUpdater(log)
    }

    @Test
    fun `should update fields correctly`() {

        val existing = Instancio.of(LocalOrderEntity::class.java)
            .set(field(LocalOrderEntity::class.java, "statusName"), OrderStatus.PAID)
            .set(field(LocalOrderEntity::class.java, "statusTitle"), "оплачено")
            .create()
        val new = Instancio.of(LocalOrderEntity::class.java)
            .set(field(LocalOrderEntity::class.java, "statusName"), OrderStatus.INACTIVE)
            .set(field(LocalOrderEntity::class.java, "statusTitle"), "отказ")
            .create()

        val updated = updater.update(existing, new)

        assertEquals(new.statusName, updated.statusName)
        assertEquals(new.statusTitle, updated.statusTitle)
        assertEquals(new.mail, updated.mail)
        assertEquals(new.paymentAmount, updated.paymentAmount)
        assertEquals(new.paymentLink, updated.paymentLink)
        assertEquals(new.eventId, updated.eventId)
        assertEquals(new.answers, updated.answers)
        assertEquals(new.promocodes, updated.promocodes)
    }

    @Test
    fun `should not update fields when status skip`() {

        val existing = Instancio.of(LocalOrderEntity::class.java)
            .set(field(LocalOrderEntity::class.java, "statusName"), OrderStatus.DELETED)
            .set(field(LocalOrderEntity::class.java, "statusTitle"), "удалено")
            .create()
        val new = Instancio.of(LocalOrderEntity::class.java)
            .set(field(LocalOrderEntity::class.java, "statusName"), OrderStatus.INACTIVE)
            .set(field(LocalOrderEntity::class.java, "statusTitle"), "отказ")
            .create()

        val updated = updater.update(existing, new)

        assertNotEquals(new.statusName, updated.statusName)
        assertNotEquals(new.statusTitle, updated.statusTitle)
        assertEquals(new.mail, updated.mail)
        assertEquals(new.paymentAmount, updated.paymentAmount)
        assertEquals(new.paymentLink, updated.paymentLink)
        assertEquals(new.eventId, updated.eventId)
        assertEquals(new.answers, updated.answers)
        assertEquals(new.promocodes, updated.promocodes)
    }


    @Test
    fun `should update tickets correctly`() {
        val existing = Instancio.create(LocalOrderEntity::class.java)
        val new = Instancio.create(LocalOrderEntity::class.java)

        val updated = updater.update(existing, new)

        assertEquals(new.tickets.size, updated.tickets.size)
        updated.tickets.forEachIndexed { index, ticket ->
            assertEquals(new.tickets[index].ticketId, ticket.ticketId)
            assertEquals(new.tickets[index].number, ticket.number)
        }
    }
}