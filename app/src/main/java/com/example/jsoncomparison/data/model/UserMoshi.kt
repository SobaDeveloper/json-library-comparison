package com.example.jsoncomparison.data.model

import com.example.jsoncomparison.data.adapter.AccountMoshiAdapter
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi

@JsonClass(generateAdapter = true)
data class UserMoshi(
    @Json(name = "user_id") val userId: String,
    @Json(name = "username") val username: String,
    @Json(name = "email") val email: String,
    @Json(name = "account") val account: AccountMoshi
)

sealed class AccountMoshi {
    abstract val accountId: String
    abstract val createdAt: String
}

@JsonClass(generateAdapter = true)
data class FreeAccountMoshi(
    @Json(name = "account_id") override val accountId: String,
    @Json(name = "created_at") override val createdAt: String,
    @Json(name = "trial_days_left") val trialDaysLeft: Int,
    @Json(name = "type") val type: String = "free"
) : AccountMoshi()

@JsonClass(generateAdapter = true)
data class PremiumAccountMoshi(
    @Json(name = "account_id") override val accountId: String,
    @Json(name = "created_at") override val createdAt: String,
    @Json(name = "subscription_tier") val subscriptionTier: String,
    @Json(name = "renewal_date") val renewalDate: String,
    @Json(name = "type") val type: String = "premium"
) : AccountMoshi()

@JsonClass(generateAdapter = true)
data class EnterpriseAccountMoshi(
    @Json(name = "account_id") override val accountId: String,
    @Json(name = "created_at") override val createdAt: String,
    @Json(name = "company_name") val companyName: String,
    @Json(name = "seat_count") val seatCount: Int,
    @Json(name = "type") val type: String = "enterprise"
) : AccountMoshi()

fun deserializeWithMoshi(jsonString: String): UserMoshi {
    val moshi = Moshi.Builder()
        .add(AccountMoshiAdapter())
        .build()

    val adapter = moshi.adapter(UserMoshi::class.java)
    return adapter.fromJson(jsonString)!!
}