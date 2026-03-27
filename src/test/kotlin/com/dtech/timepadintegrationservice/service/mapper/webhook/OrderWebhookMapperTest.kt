package com.dtech.timepadintegrationservice.service.mapper.webhook

import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import org.instancio.Instancio
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class OrderWebhookMapperTest {

    private lateinit var mapper: OrderWebhookMapper

    @BeforeEach
    fun setUp() {
        mapper = OrderWebhookMapper()
    }

    @Test
    fun `should map OrderWebhookDto to OrderWebhookEntity correctly`() {
        val dto = Instancio.create(OrderWebhookDto::class.java)

        val entity = mapper.toEntity(dto)

        assertEquals(dto.hookGuid, entity.hookGuid)
        assertEquals(dto.hookGeneratedAt, entity.hookGeneratedAt)
        assertEquals(dto.hookTriggeredAt, entity.hookTriggeredAt)
        assertEquals(dto.createdAt, entity.createdAt)
        assertEquals(dto.id, entity.orderId)
        assertEquals(dto.status.name, entity.statusName)
        assertEquals(dto.status.name.getTitle(), entity.statusTitle)
        assertEquals(dto.mail, entity.mail)
        assertEquals(dto.payment.amount, entity.paymentAmount)
        assertEquals(dto.payment.paymentLink, entity.paymentLink)
        assertEquals(dto.event.id, entity.eventId)
        assertEquals(dto.bookingRef, entity.bookingRef)
        assertEquals(dto.promocodes, entity.promocodes)
        assertNotNull(entity.lastModifiedDate)
    }

    @Test
    fun `should map tickets correctly`() {
        val dto = Instancio.create(OrderWebhookDto::class.java)

        val entity = mapper.toEntity(dto)
        val ticket = entity.tickets.first()
        val ticketDto = dto.tickets.first()

        assertEquals(ticketDto.id, ticket.ticketId)
        assertEquals(ticketDto.number, ticket.number)
        assertEquals(ticketDto.priceNominal, ticket.priceNominal)
        assertEquals(ticketDto.personalLink, ticket.personalLink)
        assertEquals(ticketDto.ticketType.id, ticket.ticketTypeId)
        assertEquals(ticketDto.ticketType.name, ticket.ticketTypeName)
        assertEquals(ticketDto.ticketType.description, ticket.ticketTypeDescription)
        assertEquals(ticketDto.ticketType.price, ticket.ticketTypePrice)
        assertEquals(ticketDto.ticketType.status, ticket.ticketTypeStatus)
        assertEquals(ticketDto.ticketType.buyAmountMin, ticket.ticketTypeBuyAmountMin)
        assertEquals(ticketDto.ticketType.buyAmountMax, ticket.ticketTypeBuyAmountMax)
        assertEquals(ticketDto.ticketType.isPromocodeLocked, ticket.ticketTypeIsPromocodeLocked)
        assertEquals(ticketDto.ticketType.remaining, ticket.ticketTypeRemaining)
        assertEquals(ticketDto.ticketType.saleEndsAt, ticket.ticketTypeSaleEndsAt)
        assertEquals(ticketDto.ticketType.isActive, ticket.ticketTypeIsActive)
        assertEquals(ticketDto.ticketType.adPartnerProfit, ticket.ticketTypeAdPartnerProfit)
        assertEquals(ticketDto.codes.ean13, ticket.codeEan13)
        assertEquals(ticketDto.codes.ean8, ticket.codeEan8)
        assertEquals(ticketDto.codes.printedCode, ticket.codePrinted)
        assertEquals(ticketDto.answers, ticket.answers)
        assertEquals(ticketDto.attendance, ticket.attendance)
        assertEquals(ticketDto.place, ticket.place)
    }

    @Test
    fun `should map bookingRef from meta aux correctly`() {
        val dto = Instancio.create(OrderWebhookDto::class.java)

        val entity = mapper.toEntity(dto)

        assertEquals(dto.bookingRef, entity.bookingRef)
    }
}