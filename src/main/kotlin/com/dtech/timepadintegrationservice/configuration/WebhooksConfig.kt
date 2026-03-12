package com.dtech.timepadintegrationservice.configuration

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "timepad.webhooks")
class WebhooksConfig {
    var orderSecretPhrase: String = ""
    var ticketSecretPhrase: String = ""
}
