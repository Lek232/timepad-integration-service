package com.dtech.timepadintegrationservice.model.dto.errors

import com.fasterxml.jackson.annotation.JsonProperty

data class TimepadErrorResponse(
    @JsonProperty("ResponseStatus")
    val responseStatus: TimepadResponseStatus? = null
)

data class TimepadResponseStatus(
    @JsonProperty("ErrorCode")
    val errorCode: String? = null,

    @JsonProperty("Message")
    val message: String? = null,

    @JsonProperty("Errors")
    val errors: List<TimepadErrorDetail>? = null
)

data class TimepadErrorDetail(
    @JsonProperty("ErrorCode")
    val errorCode: String? = null,

    @JsonProperty("FieldName")
    val fieldName: String? = null,

    @JsonProperty("Message")
    val message: String? = null
)