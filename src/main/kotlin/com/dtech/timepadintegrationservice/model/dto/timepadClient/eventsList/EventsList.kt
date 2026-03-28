package com.dtech.timepadintegrationservice.model.dto.timepadClient.eventsList

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime

@JsonIgnoreProperties(ignoreUnknown = true)
data class EventsList(
    @JsonProperty("total")
    val total: Int = 0,
    @JsonProperty("values")
    val values: List<Value> = listOf()
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Value(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("starts_at")
    val startsAt: OffsetDateTime = OffsetDateTime.now(),
    @JsonProperty("name")
    val name: String = "",
    @JsonProperty("url")
    val url: String = "",
    @JsonProperty("poster_image")
    val posterImage: PosterImage = PosterImage(),
    @JsonProperty("categories")
    val categories: List<Category> = listOf(),
    @JsonProperty("moderation_status")
    val moderationStatus: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class PosterImage(
    @JsonProperty("default_url")
    val defaultUrl: String = "",
    @JsonProperty("uploadcare_url")
    val uploadcareUrl: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Category(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("name")
    val name: String = ""
)
