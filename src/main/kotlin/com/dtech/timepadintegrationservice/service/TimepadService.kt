package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.component.mapper.local.OrderLocalMapper
import com.dtech.timepadintegrationservice.component.mapper.local.TicketLocalMapper
import com.dtech.timepadintegrationservice.component.mapper.webhook.OrderWebhookMapper
import com.dtech.timepadintegrationservice.component.mapper.webhook.TicketWebhookMapper
import com.dtech.timepadintegrationservice.component.updaters.OrderEntityUpdater
import com.dtech.timepadintegrationservice.component.updaters.TicketEntityUpdater
import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.dto.webhooks.ticket.TicketWebhookDto
import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import com.dtech.timepadintegrationservice.repository.local.TicketLocalRepo
import com.dtech.timepadintegrationservice.repository.webhook.OrderWebhookRepo
import com.dtech.timepadintegrationservice.repository.webhook.TicketWebhookRepo
import org.slf4j.Logger
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import tools.jackson.databind.ObjectMapper

@Service
class TimepadService (
    private val objectMapper: ObjectMapper,
    val orderWebhookMapper: OrderWebhookMapper,
    val orderLocalMapper: OrderLocalMapper,
    val ticketWebhookMapper: TicketWebhookMapper,
    val ticketLocalMapper: TicketLocalMapper,
    val log: Logger,
    val orderWebhookRepo: OrderWebhookRepo,
    val ticketWebhookRepo: TicketWebhookRepo,
    val orderUpdater: OrderEntityUpdater,
    val ticketUpdater: TicketEntityUpdater,
    val orderLocalRepo: OrderLocalRepo,
    val ticketLocalRepo: TicketLocalRepo,
) {

    @Async("timepadOrderTaskExecutor")
    fun processOrderAsync(payload: String) {
        try {
            val orderDto = objectMapper.readValue(payload, OrderWebhookDto::class.java)
            val newOrderEntity = orderWebhookMapper.toOrderEntity(orderDto)
           // val newLocalOrderEntity = orderLocalMapper.toOrderEntity(orderDto)
            val existingOrderEntity = orderWebhookRepo.findFirstByHookGuid(newOrderEntity.hookGuid)
            //val existingLocalOrderEntity = orderLocalRepo.findFirstByOrderId(newLocalOrderEntity.orderId)
            when {
                existingOrderEntity == null -> {
                    // ВАЖНО: Устанавливаем связь для каждого билета
                    newOrderEntity.tickets.forEach { ticket ->
                        ticket.order = newOrderEntity
                        ticket.orderWebhookGuid = newOrderEntity.hookGuid
                    }
                    orderWebhookRepo.save(newOrderEntity)
                }
                existingOrderEntity.hookGeneratedAt <= newOrderEntity.hookGeneratedAt -> {
                    // Обновляем существующий заказ
                    orderUpdater.update(existingOrderEntity, newOrderEntity)
                    orderWebhookRepo.save(existingOrderEntity)
                }
            }
            //smth with orders table
            log.info("Order webhook SUCCESS. Hook GUID: ${orderDto.hookGuid}")
        } catch (e: Exception) {
            log.warn("Order webhook ERROR: ${e.message}")
        }
    }

    @Async("timepadTicketTaskExecutor")
    fun processTicketAsync(payload: String) {
        try {
            val ticketDto = objectMapper.readValue(payload, TicketWebhookDto::class.java)
            val newTicketEntity = ticketWebhookMapper.toTicketEntity(ticketDto)
            val newLocalTicketEntity = ticketLocalMapper.toTicketEntity(ticketDto)
            val existingTicketEntity = ticketWebhookRepo.findFirstByHookGuid(newTicketEntity.hookGuid)
            val existingLocalTicketEntity = ticketLocalRepo.findFirstByTicketId(newLocalTicketEntity.ticketId)
            when {
                existingTicketEntity == null ->{
                    ticketWebhookRepo.save(newTicketEntity)
                }
                existingTicketEntity.hookGeneratedAt <= newTicketEntity.hookGeneratedAt -> {
                    ticketUpdater.update(existingTicketEntity, newTicketEntity)
                    ticketWebhookRepo.save(existingTicketEntity)
                }
            }
            //smth with tickets table
            log.info("Ticket webhook SUCCESS. Hook GUID: ${ticketDto.hookGuid}")
        } catch (e: Exception) {
            log.warn("Ticket webhook ERROR: ${e.message}")
        }
    }
}