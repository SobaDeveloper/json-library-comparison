package com.example.jsoncomparison.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class UserKS(
    @SerialName("user_id")
    val userId: String,
    val username: String,
    val email: String,
    val account: AccountKS
)

@Serializable
sealed class AccountKS {
    abstract val accountId: String
    abstract val createdAt: String
}

@Serializable
@SerialName("free")
data class FreeAccountKS(
    @SerialName("account_id") override val accountId: String,
    @SerialName("created_at") override val createdAt: String,
    @SerialName("trial_days_left") val trialDaysLeft: Int
) : AccountKS()

@Serializable
@SerialName("premium")
data class PremiumAccountKS(
    @SerialName("account_id") override val accountId: String,
    @SerialName("created_at") override val createdAt: String,
    @SerialName("subscription_tier") val subscriptionTier: String,
    @SerialName("renewal_date") val renewalDate: String
) : AccountKS()

@Serializable
@SerialName("enterprise")
data class EnterpriseAccountKS(
    @SerialName("account_id") override val accountId: String,
    @SerialName("created_at") override val createdAt: String,
    @SerialName("company_name") val companyName: String,
    @SerialName("seat_count") val seatCount: Int
) : AccountKS()

fun deserializeWithKotlinSerialization(jsonString: String): UserKS {
    val json = Json {
        classDiscriminator = "type"
        ignoreUnknownKeys = true
    }
    return json.decodeFromString(jsonString)
}