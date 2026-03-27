package com.dtech.timepadintegrationservice.model.dto.status

import com.fasterxml.jackson.annotation.JsonProperty

enum class OrderStatus {

    @JsonProperty("ok")
    OK,
    @JsonProperty("paid")
    PAID,
    @JsonProperty("booked")
    BOOKED,
    @JsonProperty("notpaid")
    NOTPAID,
    @JsonProperty("pending")
    PENDING,
    @JsonProperty("rejected")
    REJECTED,
    @JsonProperty("booked_offline")
    BOOKED_OFFLINE,
    @JsonProperty("paid_offline")
    PAID_OFFLINE,
    @JsonProperty("paid_ur")
    PAID_UR,
    @JsonProperty("transfer_payment")
    TRANSFER_PAYMENT,
    @JsonProperty("return_payment_request")
    RETURN_PAYMENT_REQUEST,
    @JsonProperty("return_payment_reject")
    RETURN_PAYMENT_REJECT,
    @JsonProperty("return_org")
    RETURN_ORG,
    @JsonProperty("return_tp")
    RETURN_TP,
    @JsonProperty("inactive")
    INACTIVE,
    @JsonProperty("deleted")
    DELETED,
    @JsonProperty("returned")
    RETURNED,

    NOT_AVAILABLE;

    fun canTransitionTo(newStatus: OrderStatus): Boolean {
        return when (this) {

            PENDING -> newStatus in setOf(
                OK,
                BOOKED,
                BOOKED_OFFLINE,
                REJECTED,
                INACTIVE,

                PAID,
                TRANSFER_PAYMENT,
                PAID_UR,
                NOTPAID,
                DELETED
            )

            OK -> newStatus in setOf(
                INACTIVE,
                REJECTED,

                DELETED,
            )

            BOOKED -> newStatus in setOf(
                PAID,
                TRANSFER_PAYMENT,
                PAID_UR,
                NOTPAID,
                INACTIVE,
                DELETED,

                REJECTED,
                RETURN_PAYMENT_REQUEST,
                RETURN_PAYMENT_REJECT,
                RETURN_ORG,
                RETURN_TP,
                RETURNED,
            )

            PAID -> newStatus in setOf(
                RETURN_PAYMENT_REQUEST,
                INACTIVE,

                DELETED,
                RETURN_PAYMENT_REJECT,
                RETURN_ORG,
                RETURN_TP,
                RETURNED
            )

            NOTPAID -> newStatus in setOf(
                DELETED,
                INACTIVE
            )

            REJECTED -> newStatus in setOf(
                DELETED,
                INACTIVE,

                OK,
                BOOKED,
            )

            BOOKED_OFFLINE -> newStatus in setOf(
                PAID_OFFLINE,
                NOTPAID,
                INACTIVE,

                RETURN_PAYMENT_REQUEST,
                RETURN_PAYMENT_REJECT,
                RETURNED,
                DELETED,
            )

            PAID_OFFLINE -> newStatus in setOf(
                RETURN_PAYMENT_REQUEST,
                INACTIVE,

                RETURN_PAYMENT_REJECT,
                RETURNED,
                DELETED,
            )

            PAID_UR -> newStatus in setOf(
                RETURN_PAYMENT_REQUEST,
                INACTIVE,

                RETURN_PAYMENT_REJECT,
                RETURN_ORG,
                RETURN_TP,
                RETURNED,
                DELETED,
            )

            TRANSFER_PAYMENT -> newStatus in setOf(
                RETURN_PAYMENT_REQUEST,
                INACTIVE,

                RETURN_PAYMENT_REJECT,
                RETURN_ORG,
                RETURN_TP,
                RETURNED,
                DELETED,
            )

            RETURN_PAYMENT_REQUEST -> newStatus in setOf(
                RETURN_PAYMENT_REJECT,
                RETURN_ORG,
                RETURN_TP,
                RETURNED,

                TRANSFER_PAYMENT,
                PAID_OFFLINE,
                PAID,
                PAID_UR,
                DELETED,
            )

            RETURN_PAYMENT_REJECT -> newStatus in setOf(
                TRANSFER_PAYMENT,
                PAID_OFFLINE,
                PAID,
                PAID_UR,
                DELETED,
            )

            INACTIVE -> newStatus in setOf(
                DELETED
            )

            RETURN_ORG, RETURN_TP, RETURNED, DELETED  -> false

            NOT_AVAILABLE -> true
        }
    }

    fun getTitle(): String {
        return when (this) {
            OK -> "ок"
            PAID -> "оплачено"
            BOOKED -> "забронировано"
            NOTPAID -> "просрочено"
            PENDING -> "заявка рассматривается"
            REJECTED -> "отклонено"
            BOOKED_OFFLINE -> "бронь для выкупа"
            PAID_OFFLINE -> "оплачено на месте"
            PAID_UR -> "оплачено компанией"
            TRANSFER_PAYMENT -> "перенесена оплата"
            RETURN_PAYMENT_REQUEST -> "запрос на возврат"
            RETURN_PAYMENT_REJECT -> "отказ возврата"
            RETURN_ORG -> "возврат организатором"
            RETURN_TP -> "возврат TimePad"
            INACTIVE -> "отказ"
            DELETED -> "удалено"
            RETURNED -> "возврат"
            NOT_AVAILABLE -> "недоступно"
        }
    }
}