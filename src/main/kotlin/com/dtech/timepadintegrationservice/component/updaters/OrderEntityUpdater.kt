package com.dtech.timepadintegrationservice.component.updaters

import com.dtech.timepadintegrationservice.model.entity.webhooks.order.OrderWebhookEntity
import org.springframework.stereotype.Component

@Component
class OrderEntityUpdater {

    fun update(existing: OrderWebhookEntity, new: OrderWebhookEntity) {
        existing.apply {
            orderId = new.orderId
            status = new.status
            mail = new.mail
            payment = new.payment
            tickets = new.tickets
            answers = new.answers
            promocodes = new.promocodes
            event = new.event
            referrer = new.referrer
            subscribedToNewsletter = new.subscribedToNewsletter
            hookTriggeredAt = new.hookTriggeredAt
            lastModifiedDate = new.lastModifiedDate
        }
    }
}