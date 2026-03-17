package com.dtech.timepadintegrationservice.configuration

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "timepad.connection")
class TimepadConnectionConfig {
    var baseUrl: String = ""
    var token: String = ""
    var connectTimeout: Long = 10
    var readTimeout: Long = 10
}