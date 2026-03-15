package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.component.mapper.local.OrderLocalMapper
import com.dtech.timepadintegrationservice.component.mapper.webhook.OrderWebhookMapper
import com.dtech.timepadintegrationservice.component.mapper.webhook.TicketWebhookMapper
import com.dtech.timepadintegrationservice.service.updaters.webhook.OrderEntityUpdater
import com.dtech.timepadintegrationservice.service.updaters.webhook.TicketEntityUpdater
import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.model.dto.webhooks.ticket.TicketWebhookDto
import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import com.dtech.timepadintegrationservice.repository.webhook.OrderWebhookRepo
import com.dtech.timepadintegrationservice.repository.webhook.TicketWebhookRepo
import com.dtech.timepadintegrationservice.service.updaters.local.LocalOrderEntityUpdater
import org.slf4j.Logger
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tools.jackson.databind.ObjectMapper

@Service

class TimepadService (
    private val objectMapper: ObjectMapper,
    val orderWebhookMapper: OrderWebhookMapper,
    val ticketWebhookMapper: TicketWebhookMapper,
    val orderLocalMapper: OrderLocalMapper,
    val log: Logger,
    val orderWebhookRepo: OrderWebhookRepo,
    val ticketWebhookRepo: TicketWebhookRepo,
    val orderLocalRepo: OrderLocalRepo,
    val orderUpdater: OrderEntityUpdater,
    val ticketUpdater: TicketEntityUpdater,
    val localOrderUpdater: LocalOrderEntityUpdater,
) {

    @Async("timepadOrderTaskExecutor")
    @Transactional(rollbackFor = [Exception::class])
    fun processOrderAsync(payload: String) {
        try {
            val orderDto = objectMapper.readValue(payload, OrderWebhookDto::class.java)
            val newOrderEntity = orderWebhookMapper.toEntity(orderDto)
            val existingOrderEntity = orderWebhookRepo.findFirstByHookGuid(newOrderEntity.hookGuid)
            when {
                existingOrderEntity == null -> {
                    orderWebhookRepo.save(newOrderEntity)
                    log.debug("New webhook order saved. Hook GUID: ${orderDto.hookGuid}")
                }

                existingOrderEntity.hookTriggeredAt <= newOrderEntity.hookTriggeredAt -> {
                    orderUpdater.update(existingOrderEntity, newOrderEntity)
                    log.debug("Webhook order updated. Hook GUID: ${orderDto.hookGuid}")
                }

                else -> {
                    log.info("Skipping outdated webhook. Current: ${existingOrderEntity.hookTriggeredAt}, " +
                            "New: ${newOrderEntity.hookTriggeredAt}")
                    return
                }
            }

            processLocalOrder(orderDto)

        } catch (e: Exception) {
            log.warn("Order ERROR: ${e.message}", e)
            throw e
        }
    }

    fun processLocalOrder(orderDto: OrderWebhookDto) {
        val newLocalOrderEntity = orderLocalMapper.toEntity(orderDto)
        val existingLocalOrderEntity = orderLocalRepo.findFirstByOrderId(newLocalOrderEntity.orderId)
        val lastTriggeredWebhook = orderWebhookRepo.findFirstByOrderIdOrderByHookTriggeredAtDesc(newLocalOrderEntity.orderId)
        when {
            existingLocalOrderEntity == null -> {
                orderLocalRepo.save(newLocalOrderEntity)
                log.info("New local order created. Order ID: ${orderDto.id}")
            }

            lastTriggeredWebhook != null && lastTriggeredWebhook.hookTriggeredAt <= orderDto.hookTriggeredAt -> {
                val oldStatus = existingLocalOrderEntity.statusName

                localOrderUpdater.update(existingLocalOrderEntity, newLocalOrderEntity)
                orderLocalRepo.save(existingLocalOrderEntity)

                if (oldStatus != existingLocalOrderEntity.statusName) {
                    log.info("Order ${orderDto.id} status changed: $oldStatus -> ${existingLocalOrderEntity.statusName}")
                } else {
                    log.info("Existing order updated (status unchanged). Order ID: ${orderDto.id}")
                }
            }
            else -> {
                log.info("Skipping outdated webhook for order ID: ${orderDto.id}. " +
                        "Current: ${lastTriggeredWebhook?.hookTriggeredAt}, " +
                        "New: ${orderDto.hookTriggeredAt}")
            }
        }
    }

    @Async("timepadTicketTaskExecutor")
    @Transactional
    fun processTicketAsync(payload: String) {
        try {
            val ticketDto = objectMapper.readValue(payload, TicketWebhookDto::class.java)
            val newTicketEntity = ticketWebhookMapper.toTicketEntity(ticketDto)
            val existingTicketEntity = ticketWebhookRepo.findFirstByHookGuid(newTicketEntity.hookGuid)
            when {
                existingTicketEntity == null ->{
                    ticketWebhookRepo.save(newTicketEntity)
                }
                existingTicketEntity.hookGeneratedAt <= newTicketEntity.hookGeneratedAt -> {
                    ticketUpdater.update(existingTicketEntity, newTicketEntity)
                    ticketWebhookRepo.save(existingTicketEntity)
                }
            }
            log.debug("Ticket webhook SUCCESS. Hook GUID: ${ticketDto.hookGuid}")
        } catch (e: Exception) {
            log.warn("Ticket webhook ERROR: ${e.message}", e)
        }
    }
}