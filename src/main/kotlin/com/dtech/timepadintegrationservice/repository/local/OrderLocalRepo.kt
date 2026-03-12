package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.local.order.OrderLocalEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderLocalRepo : JpaRepository<OrderLocalEntity, Long> {

    fun findFirstByOrderId(orderId: Long): OrderLocalEntity?
}