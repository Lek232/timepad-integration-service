package com.dtech.timepadintegrationservice.model.dto.timepadClient.event

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime


@JsonIgnoreProperties(ignoreUnknown = true)
data class Event(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("created_at")
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    @JsonProperty("starts_at")
    val startsAt: OffsetDateTime = OffsetDateTime.now(),
    @JsonProperty("ends_at")
    val endsAt: OffsetDateTime = OffsetDateTime.now(),
    @JsonProperty("name")
    val name: String = "",
    @JsonProperty("status")
    val status: String = "",
    @JsonProperty("description_short")
    val descriptionShort: String = "",
    @JsonProperty("description_html")
    val descriptionHtml: String = "",
    @JsonProperty("url")
    val url: String = "",
    @JsonProperty("poster_image")
    val posterImage: PosterImage? = null,
    @JsonProperty("ad_partner_percent")
    val adPartnerPercent: Int = 0,
    @JsonProperty("locale")
    val locale: String = "",
    @JsonProperty("location")
    val location: Location? = null,
    @JsonProperty("organization")
    val organization: Organization? = null,
    @JsonProperty("categories")
    val categories: List<Category>? = null,
    @JsonProperty("tickets_limit")
    val ticketsLimit: Int = 0,
    @JsonProperty("ticket_types")
    val ticketTypes: List<TicketType>? = null,
    @JsonProperty("personal_links")
    val personalLinks: List<String>? = null,
    @JsonProperty("questions")
    val questions: List<Question>? = null,
    @JsonProperty("age_limit")
    val ageLimit: String = "",
    @JsonProperty("widgets")
    val widgets: Widget? = null,
    @JsonProperty("properties")
    val properties: List<String>? = null,
    @JsonProperty("moderation_status")
    val moderationStatus: String = "",
    @JsonProperty("access_status")
    val accessStatus: String = "",
    @JsonProperty("registration_data")
    val registrationData: RegistrationData? = null,
    @JsonProperty("is_sending_free_tickets")
    val isSendingFreeTickets: Boolean = false,
    @JsonProperty("personal_link_title")
    val personalLinkTitle: String = "",
    @JsonProperty("reservation_period")
    val reservationPeriod: Int = 0
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class PosterImage(
    @JsonProperty("default_url")
    val defaultUrl: String = "",
    @JsonProperty("uploadcare_url")
    val uploadcareUrl: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Location(
    @JsonProperty("country")
    val country: String = "",
    @JsonProperty("city")
    val city: String = "",
    @JsonProperty("address")
    val address: String = "",
    @JsonProperty("coordinates")
    val coordinates: List<Double>? = null
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Organization(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("name")
    val name: String = "",
    @JsonProperty("description_html")
    val descriptionHtml: String? = null,
    @JsonProperty("url")
    val url: String = "",
    @JsonProperty("logo_image")
    val logoImage: LogoImage? = null,
    @JsonProperty("subdomain")
    val subdomain: String = "",
    @JsonProperty("permissions")
    val permissions: List<String>? = null
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Category(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("name")
    val name: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class TicketType(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("name")
    val name: String = "",
    @JsonProperty("description")
    val description: String = "",
    @JsonProperty("buy_amount_min")
    val buyAmountMin: Int = 0,
    @JsonProperty("buy_amount_max")
    val buyAmountMax: Int = 0,
    @JsonProperty("price")
    val price: Double = 0.0,
    @JsonProperty("is_promocode_locked")
    val isPromocodeLocked: Boolean = false,
    @JsonProperty("remaining")
    val remaining: Int? = null,
    @JsonProperty("sale_ends_at")
    val saleEndsAt: OffsetDateTime? = null,
    @JsonProperty("sale_starts_at")
    val saleStartsAt: OffsetDateTime? = null,
    @JsonProperty("public_key")
    val publicKey: String = "",
    @JsonProperty("is_active")
    val isActive: Boolean = false,
    @JsonProperty("ad_partner_profit")
    val adPartnerProfit: Double = 0.0,
    @JsonProperty("send_personal_links")
    val sendPersonalLinks: Boolean = false,
    @JsonProperty("sold")
    val sold: Int? = null,
    @JsonProperty("attended")
    val attended: Int? = null,
    @JsonProperty("limit")
    val limit: Int = 0,
    @JsonProperty("status")
    val status: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Question(
    @JsonProperty("field_id")
    val fieldId: String = "",
    @JsonProperty("name")
    val name: String = "",
    @JsonProperty("comment")
    val comment: String? = null,
    @JsonProperty("type")
    val type: QuestionType = QuestionType.TEXT,
    @JsonProperty("possible_answers")
    val possibleAnswers: List<PossibleAnswer>? = null,
    @JsonProperty("is_mandatory")
    val isMandatory: Boolean = false,
    @JsonProperty("is_for_every_visitor")
    val isForEveryVisitor: Boolean = false,
    @JsonProperty("meta")
    val meta: Meta? = null
)

enum class QuestionType {
    @JsonProperty("text")
    TEXT,

    @JsonProperty("multiline_text")
    MULTILINE_TEXT,

    @JsonProperty("select_one")
    SELECT_ONE,

    @JsonProperty("select_many")
    SELECT_MANY,

    @JsonProperty("upload")
    UPLOAD,

    @JsonProperty("agree")
    AGREE,

    @JsonProperty("check")
    CHECK,
}

@JsonIgnoreProperties(ignoreUnknown = true)
data class Widget(
    @JsonProperty("code_html")
    val codeHtml: String? = null
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class RegistrationData(
    @JsonProperty("price_max")
    val priceMax: Double = 0.0,
    @JsonProperty("price_min")
    val priceMin: Double = 0.0,
    @JsonProperty("sale_ends_at")
    val saleEndsAt: String = "",
    @JsonProperty("tickets_total")
    val ticketsTotal: Int = 0,
    @JsonProperty("tickets_limit")
    val ticketsLimit: Int = 0,
    @JsonProperty("is_registration_open")
    val isRegistrationOpen: Boolean = false
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class LogoImage(
    @JsonProperty("default_url")
    val defaultUrl: String = "",
    @JsonProperty("uploadcare_url")
    val uploadcareUrl: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class PossibleAnswer(
    @JsonProperty("id")
    val id: Int = 0,
    @JsonProperty("name")
    val name: String = ""
)

@JsonIgnoreProperties(ignoreUnknown = true)
class Meta