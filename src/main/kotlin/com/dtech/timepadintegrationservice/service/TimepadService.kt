package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.service.mapper.local.OrderLocalMapper
import com.dtech.timepadintegrationservice.service.mapper.webhook.OrderWebhookMapper
import com.dtech.timepadintegrationservice.service.updaters.webhook.OrderEntityUpdater
import com.dtech.timepadintegrationservice.model.dto.webhooks.order.OrderWebhookDto
import com.dtech.timepadintegrationservice.repository.local.OrderLocalRepo
import com.dtech.timepadintegrationservice.repository.local.OrderLocalTicketRepo
import com.dtech.timepadintegrationservice.repository.local.UserOrderRelationRepo
import com.dtech.timepadintegrationservice.repository.webhook.OrderWebhookRepo
import com.dtech.timepadintegrationservice.service.updaters.local.LocalOrderEntityUpdater
import org.slf4j.Logger
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import tools.jackson.databind.ObjectMapper
import java.time.LocalDateTime

@Service

class TimepadService (
    private val objectMapper: ObjectMapper,
    val orderWebhookMapper: OrderWebhookMapper,
    val orderLocalMapper: OrderLocalMapper,
    val log: Logger,
    val orderWebhookRepo: OrderWebhookRepo,
    val orderLocalRepo: OrderLocalRepo,
    val orderLocalTicketRepo: OrderLocalTicketRepo,
    val orderUpdater: OrderEntityUpdater,
    val localOrderUpdater: LocalOrderEntityUpdater,
    val userOrderRelationRepo: UserOrderRelationRepo,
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

            processLocalOrder(orderDto, newOrderEntity.hookTriggeredAt)

        } catch (e: Exception) {
            log.warn("Order ERROR: ${e.message}", e)
            throw e
        }
    }

    fun processLocalOrder(orderDto: OrderWebhookDto, lastTriggeredAt: LocalDateTime) {
        val newLocalOrderEntity = orderLocalMapper.toEntity(orderDto)
        val existingLocalOrderEntity = orderLocalRepo.findFirstByOrderId(newLocalOrderEntity.orderId)

        when {
            existingLocalOrderEntity == null -> {
                val orderWithoutTickets = newLocalOrderEntity.copy(tickets = mutableListOf())
                val savedOrder = orderLocalRepo.save(orderWithoutTickets)

                val tickets = orderLocalMapper.toTicketEntity(savedOrder, orderDto)

                orderLocalTicketRepo.saveAll(tickets)

                log.info("New local order created. Order ID: ${orderDto.id}")

                orderDto.bookingRef?.let { bookingRef ->
                    val relation = userOrderRelationRepo.findFirstByBookingRef(bookingRef)
                    if (relation != null) {
                        val updatedRelation = relation.copy(orderId = orderDto.id)
                        userOrderRelationRepo.save(updatedRelation)
                        log.info("Linked order ${orderDto.id} to user ${relation.userId} via bookingRef $bookingRef")
                    } else {
                        log.info("Received webhook with unknown bookingRef: $bookingRef")
                    }
                }
            }

            lastTriggeredAt <= orderDto.hookTriggeredAt -> {
                val oldStatus = existingLocalOrderEntity.statusName

                val updatedEntity = localOrderUpdater.update(existingLocalOrderEntity, newLocalOrderEntity)
                orderLocalRepo.save(updatedEntity)

                if (oldStatus != updatedEntity.statusName) {
                    log.info("Order ${orderDto.id} status changed: $oldStatus -> ${updatedEntity.statusName}")
                } else {
                    log.info("Existing order updated (status unchanged). Order ID: ${orderDto.id}")
                }

                if (existingLocalOrderEntity.bookingRef == null && orderDto.bookingRef != null) {
                    orderDto.bookingRef?.let { bookingRef ->
                        val relation = userOrderRelationRepo.findFirstByBookingRef(bookingRef)
                        if (relation != null) {
                            val updatedRelation = relation.copy(orderId = orderDto.id)
                            userOrderRelationRepo.save(updatedRelation)
                            log.info("Linked existing order ${orderDto.id} to user ${relation.userId}")
                        }
                    }
                }
            }
            else -> {
                log.info("Skipping outdated webhook for order ID: ${orderDto.id}. " +
                        "Current: $lastTriggeredAt, " +
                        "New: ${orderDto.hookTriggeredAt}")
            }
        }
    }
}