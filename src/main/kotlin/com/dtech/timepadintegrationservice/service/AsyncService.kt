package com.dtech.timepadintegrationservice.service

import com.dtech.timepadintegrationservice.service.TimepadService
import org.slf4j.Logger
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service

@Service
class AsyncService(
    private val timepadService: TimepadService,
    private val log: Logger,
) {

    @Async("timepadOrderTaskExecutor")
    fun processOrderAsync(payload: String) {
        try {
            timepadService.processOrderSync(payload)
        } catch (e: Exception) {
            log.error("Order processing failed: ${e.message}", e)
        }
    }
}