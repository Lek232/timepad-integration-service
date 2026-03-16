package com.dtech.timepadintegrationservice.configuration

import org.slf4j.Logger
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.annotation.AsyncConfigurer
import org.springframework.scheduling.annotation.EnableAsync
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor
import java.util.concurrent.Executor

@Configuration
@EnableAsync
class AsyncConfig(
    val log: Logger,
) : AsyncConfigurer {

    @Bean(name = ["timepadOrderTaskExecutor"])
    fun timepadOrderTaskExecutor(): Executor {
        return ThreadPoolTaskExecutor().apply {
            corePoolSize = 2
            maxPoolSize = 5
            queueCapacity = 100
            setThreadNamePrefix("TimepadOrderAsync-")
            initialize()
        }
    }

    @Bean(name = ["timepadTicketTaskExecutor"])
    fun timepadTicketTaskExecutor(): Executor {
        return ThreadPoolTaskExecutor().apply {
            corePoolSize = 2
            maxPoolSize = 5
            queueCapacity = 100
            setThreadNamePrefix("TimepadTicketAsync-")
            initialize()
        }
    }

    override fun getAsyncUncaughtExceptionHandler(): AsyncUncaughtExceptionHandler {
        return AsyncUncaughtExceptionHandler { ex, method, params ->
            log.error("Асинхронная ошибка в методе ${method.name}: ${ex.message}")
        }
    }
}