package com.dtech.timepadintegrationservice.component.webhooks

import com.dtech.timepadintegrationservice.service.TimepadService
import org.apache.commons.codec.binary.Hex
import org.slf4j.Logger
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Component
import java.security.MessageDigest
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

@Component
class WebhookHandling (
    val timepadWebhookService: TimepadService,
    val log: Logger,
) {

    fun webhookHandling(payload: String, signatureHeader: String?, secret: String, type: String): ResponseEntity<String>{
        log.info("Webhook /$type in process...")
        if (signatureHeader == null || !isSignatureValid(payload, signatureHeader, secret)) {
            log.warn("Webhook от Timepad для /$type отклонен: неверная подпись или заголовок отсутствует.")
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Invalid signature")
        }
        return try {

            when(type){
                "order" -> timepadWebhookService.processOrderAsync(payload)
                "ticket" -> timepadWebhookService.processTicketAsync(payload)
            }
            ResponseEntity.ok("Webhook accepted and processing")

        } catch (e: Exception) {
            log.warn("Ошибка при проверке вебхука заказа ${e.message}")
            ResponseEntity.ok("Webhook accepted")
        }
    }

    private fun isSignatureValid(payload: String, signatureHeader: String, secret: String): Boolean {
        return try {
            val mac = Mac.getInstance("HmacSHA1")
            val secretKey = SecretKeySpec(secret.toByteArray(Charsets.UTF_8), "HmacSHA1")
            mac.init(secretKey)
            val computedSignature = Hex.encodeHexString(mac.doFinal(payload.toByteArray(Charsets.UTF_8)))
            val expectedSignature = signatureHeader.removePrefix("sha1=")
            MessageDigest.isEqual(computedSignature.toByteArray(), expectedSignature.toByteArray())
        } catch (e: Exception) {
            log.warn("Ошибка при вычислении подписи: ${e.message}")
            false
        }
    }
}