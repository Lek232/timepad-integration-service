package com.dtech.timepadintegrationservice.repository.local

import com.dtech.timepadintegrationservice.model.entity.local.ticket.TicketLocalEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TicketLocalRepo : JpaRepository<TicketLocalEntity, Long> {

    fun findFirstByTicketId(ticketId: String): TicketLocalEntity?
}