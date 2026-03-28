package com.dtech.timepadintegrationservice.model.dto.timepadClient.order

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime

@JsonIgnoreProperties(ignoreUnknown = true)
class Order(
    @JsonProperty("eventSessionId")
    val eventSessionId: Int,
    @JsonProperty("id")
    val id: Long,
    @JsonProperty("created_at")
    val createdAt: OffsetDateTime,
    @JsonProperty("status")
    val status: Status,
    @JsonProperty("mail")
    val mail: String,
    @JsonProperty("payment")
    val payment: Payment,
    @JsonProperty("tickets")
    val tickets: List<TicketOrder>,
    @JsonProperty("promocodes")
    val promocodes: Promocodes,
    @JsonProperty("organization")
    val organization: OrganizationOrder,
    @JsonProperty("referrer")
    val referrer: Referrer,
    @JsonProperty("subscribed_to_newsletter")
    val subscribedToNewsletter: Boolean,
    @JsonProperty("meta")
    val meta: Meta,
    @JsonProperty("_links")
    val links: Links
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Status(
    @JsonProperty("name")
    val name: String,
    @JsonProperty("title")
    val title: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Payment(
    @JsonProperty("amount")
    val amount: Int,
    @JsonProperty("discount")
    val discount: Double
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class TicketOrder(
    @JsonProperty("id")
    val id: Int,
    @JsonProperty("number")
    val number: String,
    @JsonProperty("price_nominal")
    val priceNominal: String,
    @JsonProperty("answers")
    val answers: Answers,
    @JsonProperty("ticket_type")
    val ticketType: TicketType,
    @JsonProperty("attendance")
    val attendance: Attendance,
    @JsonProperty("place")
    val place: Place,
    @JsonProperty("codes")
    val codes: Codes,
    @JsonProperty("personal_link")
    val personalLink: Boolean,
    @JsonProperty("check_in")
    val checkIn: Boolean
)

@JsonIgnoreProperties(ignoreUnknown = true)
class Promocodes

@JsonIgnoreProperties(ignoreUnknown = true)
class OrganizationOrder

@JsonIgnoreProperties(ignoreUnknown = true)
data class Referrer(
    @JsonProperty("campaign")
    val campaign: String,
    @JsonProperty("medium")
    val medium: String,
    @JsonProperty("source")
    val source: String,
    @JsonProperty("content")
    val content: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Meta(
    @JsonProperty("request_snapshot")
    val requestSnapshot: RequestSnapshot,
    @JsonProperty("registration_event_tikets_left")
    val registrationEventTiketsLeft: RegistrationEventTiketsLeft,
    @JsonProperty("policy_metadata_snapshot")
    val policyMetadataSnapshot: PolicyMetadataSnapshot,
    @JsonProperty("pricing_changes_snapshot")
    val pricingChangesSnapshot: PricingChangesSnapshot,
    @JsonProperty("order_only_discount")
    val orderOnlyDiscount: Double,
    @JsonProperty("stat_metadata")
    val statMetadata: StatMetadataX,
    @JsonProperty("aux")
    val aux: AuxX,
    @JsonProperty("used_promocodes")
    val usedPromocodes: UsedPromocodes,
    @JsonProperty("subscribe")
    val subscribe: Boolean,
    @JsonProperty("subscribe_digest")
    val subscribeDigest: Boolean,
    @JsonProperty("referringMAId")
    val referringMAId: Long,
    @JsonProperty("culture")
    val culture: String,
    @JsonProperty("reg_source")
    val regSource: String,
    @JsonProperty("second_phase_done")
    val secondPhaseDone: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
class Links

@JsonIgnoreProperties(ignoreUnknown = true)
data class Answers(
    @JsonProperty("mail")
    val mail: String,
    @JsonProperty("surname")
    val surname: String,
    @JsonProperty("name")
    val name: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class TicketType(
    @JsonProperty("id")
    val id: Long,
    @JsonProperty("name")
    val name: String,
    @JsonProperty("description")
    val description: String,
    @JsonProperty("buy_amount_min")
    val buyAmountMin: Int,
    @JsonProperty("buy_amount_max")
    val buyAmountMax: Int,
    @JsonProperty("price")
    val price: Double,
    @JsonProperty("is_promocode_locked")
    val isPromocodeLocked: Boolean,
    @JsonProperty("remaining")
    val remaining: Int,
    @JsonProperty("sale_ends_at")
    val saleEndsAt: String,
    @JsonProperty("public_key")
    val publicKey: String,
    @JsonProperty("is_active")
    val isActive: Boolean,
    @JsonProperty("ad_partner_profit")
    val adPartnerProfit: Double,
    @JsonProperty("send_personal_links")
    val sendPersonalLinks: Boolean,
    @JsonProperty("sold")
    val sold: Int,
    @JsonProperty("attended")
    val attended: Int,
    @JsonProperty("limit")
    val limit: Int,
    @JsonProperty("status")
    val status: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Attendance(
    @JsonProperty("starts_at")
    val startsAt: OffsetDateTime
)

@JsonIgnoreProperties(ignoreUnknown = true)
class Place

@JsonIgnoreProperties(ignoreUnknown = true)
data class Codes(
    @JsonProperty("ean13")
    val ean13: String,
    @JsonProperty("ean8")
    val ean8: String,
    @JsonProperty("printed_code")
    val printedCode: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class RequestSnapshot(
    @JsonProperty("res")
    val res: Res,
    @JsonProperty("user_forms")
    val userForms: List<UserForm>,
    @JsonProperty("payment_method")
    val paymentMethod: String,
    @JsonProperty("accepted_terms")
    val acceptedTerms: String,
    @JsonProperty("tickets")
    val tickets: List<TicketX>,
    @JsonProperty("locale")
    val locale: String,
    @JsonProperty("aux")
    val aux: AuxX,
    @JsonProperty("referer")
    val referer: String,
    @JsonProperty("stat_metadata")
    val statMetadata: StatMetadataX
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class RegistrationEventTiketsLeft(
    @JsonProperty("7912617")
    val x7912617: Int,
    @JsonProperty("7912618")
    val x7912618: Int
)

@JsonIgnoreProperties(ignoreUnknown = true)
class PolicyMetadataSnapshot

@JsonIgnoreProperties(ignoreUnknown = true)
data class PricingChangesSnapshot(
    @JsonProperty("total")
    val total: Double,
    @JsonProperty("nominal")
    val nominal: Double,
    @JsonProperty("total_discount")
    val totalDiscount: Double,
    @JsonProperty("order_discount")
    val orderDiscount: Double,
    @JsonProperty("ticket_types")
    val ticketTypes: List<TicketTypeX>,
    @JsonProperty("is_best_only_discount_applied")
    val isBestOnlyDiscountApplied: Boolean
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class StatMetadataX(
    @JsonProperty("event_id")
    val eventId: String,
    @JsonProperty("org_id")
    val orgId: String,
    @JsonProperty("event_cats")
    val eventCats: String,
    @JsonProperty("reg_count")
    val regCount: String,
    @JsonProperty("questions_count")
    val questionsCount: String,
    @JsonProperty("max_price")
    val maxPrice: String,
    @JsonProperty("from")
    val from: String,
    @JsonProperty("widget_mode")
    val widgetMode: String,
    @JsonProperty("widget_id")
    val widgetId: String,
    @JsonProperty("widget_consumer_url")
    val widgetConsumerUrl: String,
    @JsonProperty("use_multireg")
    val useMultireg: String,
    @JsonProperty("widget_use_multiank")
    val widgetUseMultiank: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class AuxX(
    @JsonProperty("use_ticket_remind")
    val useTicketRemind: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
class UsedPromocodes

@JsonIgnoreProperties(ignoreUnknown = true)
data class Res(
    @JsonProperty("7912617")
    val x7912617: String,
    @JsonProperty("7912618")
    val x7912618: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class UserForm(
    @JsonProperty("mail")
    val mail: String,
    @JsonProperty("surname")
    val surname: String,
    @JsonProperty("name")
    val name: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class TicketX(
    @JsonProperty("re_id")
    val reId: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class TicketTypeX(
    @JsonProperty("cat_id")
    val catId: Long,
    @JsonProperty("price")
    val price: Double,
    @JsonProperty("discount")
    val discount: Double,
    @JsonProperty("nominal")
    val nominal: Double
)