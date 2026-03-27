package com.dtech.timepadintegrationservice.component.webhooks

import com.dtech.timepadintegrationservice.configuration.WebhooksConfig
import com.dtech.timepadintegrationservice.service.TimepadService
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify
import org.apache.commons.codec.binary.Hex
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.slf4j.Logger
import org.springframework.http.HttpStatus
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

class WebhookHandlingTest {

    private val timepadService: TimepadService = mockk()
    private val log: Logger = mockk()
    private lateinit var webhookHandling: WebhookHandling
    private lateinit var webhooksConfig: WebhooksConfig

    @BeforeEach
    fun setUp() {
        webhooksConfig = WebhooksConfig().apply {
            orderSecretPhrase = "test-secret"
        }
        webhookHandling = WebhookHandling(timepadService, log, webhooksConfig)

        every { log.warn(any()) } just runs
        every { log.debug(any()) } just runs
        every { log.error(any()) } just runs
    }

    @Test
    fun `should accept webhook with valid signature`() {
        val payload = "{\"test\": \"data\"}"
        val signature = generateHmacSha1Signature(payload, "test-secret")

        every { timepadService.processOrderAsync(payload) } just runs

        val response = webhookHandling.webhookHandling(payload, signature, "order")

        assertEquals(HttpStatus.OK, response.statusCode)
        verify(exactly = 1) { timepadService.processOrderAsync(payload) }
    }

    @Test
    fun `should reject webhook with invalid signature`() {
        val payload = "{\"test\": \"data\"}"
        val invalidSignature = "sha1=invalid_signature"

        val response = webhookHandling.webhookHandling(payload, invalidSignature, "order")

        assertEquals(HttpStatus.FORBIDDEN, response.statusCode)
        verify(exactly = 0) { timepadService.processOrderAsync(any()) }
    }

    @Test
    fun `should reject webhook with missing signature header`() {
        val payload = "{\"test\": \"data\"}"

        val response = webhookHandling.webhookHandling(payload, null, "order")

        assertEquals(HttpStatus.FORBIDDEN, response.statusCode)
        verify(exactly = 0) { timepadService.processOrderAsync(any()) }
    }

    @Test
    fun `should handle exception from service`() {
        val payload = "{\"test\": \"data\"}"
        val signature = generateHmacSha1Signature(payload, "test-secret")

        every { timepadService.processOrderAsync(payload) } throws RuntimeException("Service error")

        val response = webhookHandling.webhookHandling(payload, signature, "order")

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.statusCode)
    }

    private fun generateHmacSha1Signature(payload: String, secret: String): String {
        val mac = Mac.getInstance("HmacSHA1")
        val secretKey = SecretKeySpec(secret.toByteArray(), "HmacSHA1")
        mac.init(secretKey)
        val signature = Hex.encodeHexString(mac.doFinal(payload.toByteArray()))
        return "sha1=$signature"
    }
}