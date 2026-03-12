package com.dtech.timepadintegrationservice.configuration

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "timepad.query-param")
class QueryParamConfig {
    var organizationId: Long = 0
    var eventAccessStatus: List<String> = emptyList()
    var eventModerationStatus: List<String> = emptyList()
    var limit: Int = 0
    var skip: Int = 0
}