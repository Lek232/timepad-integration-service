package com.dtech.timepadintegrationservice

import com.dtech.timepadintegrationservice.configuration.QueryParamConfig
import com.dtech.timepadintegrationservice.configuration.TimepadConnectionConfig
import com.dtech.timepadintegrationservice.configuration.WebhooksConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication

@SpringBootApplication
@EnableConfigurationProperties(
    TimepadConnectionConfig::class,
    QueryParamConfig::class,
    WebhooksConfig::class
)
class TimepadIntegrationServiceApplication

fun main(args: Array<String>) {
	runApplication<TimepadIntegrationServiceApplication>(*args)
}
