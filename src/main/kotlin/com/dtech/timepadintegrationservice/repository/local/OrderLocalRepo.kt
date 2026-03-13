package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.local.order.LocalOrderEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderLocalRepo : JpaRepository<LocalOrderEntity, Long> {

    fun findFirstByOrderId(orderId: Long): LocalOrderEntity?
}