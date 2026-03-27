package com.dtech.timepadintegrationservice.model.dto.status

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class OrderStatusTest {

    @Test
    fun `should return correct title for each status`() {
        assertEquals("ок", OrderStatus.OK.getTitle())
        assertEquals("оплачено", OrderStatus.PAID.getTitle())
        assertEquals("забронировано", OrderStatus.BOOKED.getTitle())
        assertEquals("просрочено", OrderStatus.NOTPAID.getTitle())
        assertEquals("заявка рассматривается", OrderStatus.PENDING.getTitle())
        assertEquals("отклонено", OrderStatus.REJECTED.getTitle())
        assertEquals("бронь для выкупа", OrderStatus.BOOKED_OFFLINE.getTitle())
        assertEquals("оплачено на месте", OrderStatus.PAID_OFFLINE.getTitle())
        assertEquals("оплачено компанией", OrderStatus.PAID_UR.getTitle())
        assertEquals("перенесена оплата", OrderStatus.TRANSFER_PAYMENT.getTitle())
        assertEquals("запрос на возврат", OrderStatus.RETURN_PAYMENT_REQUEST.getTitle())
        assertEquals("отказ возврата", OrderStatus.RETURN_PAYMENT_REJECT.getTitle())
        assertEquals("возврат организатором", OrderStatus.RETURN_ORG.getTitle())
        assertEquals("возврат TimePad", OrderStatus.RETURN_TP.getTitle())
        assertEquals("отказ", OrderStatus.INACTIVE.getTitle())
        assertEquals("удалено", OrderStatus.DELETED.getTitle())
        assertEquals("возврат", OrderStatus.RETURNED.getTitle())
        assertEquals("недоступно", OrderStatus.NOT_AVAILABLE.getTitle())
    }

    @Test
    fun `should allow valid status transitions`() {
        assertTrue(OrderStatus.PENDING.canTransitionTo(OrderStatus.OK))
        assertTrue(OrderStatus.PENDING.canTransitionTo(OrderStatus.BOOKED))
        assertTrue(OrderStatus.PENDING.canTransitionTo(OrderStatus.REJECTED))
        assertTrue(OrderStatus.BOOKED.canTransitionTo(OrderStatus.PAID))
        assertTrue(OrderStatus.PAID.canTransitionTo(OrderStatus.RETURN_PAYMENT_REQUEST))
        assertTrue(OrderStatus.BOOKED_OFFLINE.canTransitionTo(OrderStatus.PAID_OFFLINE))
        assertTrue(OrderStatus.RETURN_PAYMENT_REQUEST.canTransitionTo(OrderStatus.RETURN_PAYMENT_REJECT))
    }

    @Test
    fun `should not allow invalid status transitions`() {
        assertFalse(OrderStatus.PAID.canTransitionTo(OrderStatus.PENDING))
        assertFalse(OrderStatus.DELETED.canTransitionTo(OrderStatus.OK))
        assertFalse(OrderStatus.RETURNED.canTransitionTo(OrderStatus.PAID))
        assertFalse(OrderStatus.INACTIVE.canTransitionTo(OrderStatus.BOOKED))
        assertFalse(OrderStatus.REJECTED.canTransitionTo(OrderStatus.PAID))
    }
}
