package com.dtech.timepadintegrationservice.service.mapper.local

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import org.instancio.Instancio
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class OrderLocalMapperTest {

    private lateinit var mapper: OrderLocalMapper

    @BeforeEach
    fun setUp() {
        mapper = OrderLocalMapper()
    }

    @Test
    fun `should map OrderWebhookDto to LocalOrderEntity correctly`() {

        val dto = createTestOrderWebhookDto()

        val entity = mapper.toEntity(dto)

        assertEquals(dto.id, entity.orderId)
        assertEquals(dto.createdAt, entity.createdAt)
        assertEquals(dto.status.name, entity.statusName)
        assertEquals(dto.mail, entity.mail)
        assertEquals(dto.payment.amount, entity.paymentAmount)
        assertEquals(dto.event.id, entity.eventId)
        assertEquals(dto.bookingRef, entity.bookingRef)
        assertEquals(dto.tickets.size, entity.tickets.size)
    }

    @Test
    fun `should map tickets correctly when tickets are present`() {

        val dto = createTestOrderWebhookDto()

        val entity = mapper.toEntity(dto)

        assertEquals(dto.tickets.size, entity.tickets.size)
        entity.tickets.forEachIndexed { index, ticket ->
            assertEquals(dto.tickets[index].id, ticket.ticketId)
            assertEquals(dto.tickets[index].number, ticket.number)
            assertEquals(dto.tickets[index].ticketType.name, ticket.ticketTypeName)
        }
    }

    @Test
    fun `should handle null answers and promocodes`() {

        val dto = createTestOrderWebhookDto().copy(
            answers = null,
            promocodes = null
        )

        val entity = mapper.toEntity(dto)

        assertTrue(entity.answers.isEmpty())
        assertTrue(entity.promocodes.isEmpty())
    }

    private fun createTestOrderWebhookDto(): OrderWebhookDto {
        return Instancio.create(OrderWebhookDto::class.java)
    }
}