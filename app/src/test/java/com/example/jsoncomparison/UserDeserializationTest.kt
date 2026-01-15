package com.example.jsoncomparison

import com.example.jsoncomparison.data.adapter.AccountMoshiAdapter
import com.example.jsoncomparison.data.model.EnterpriseAccountMoshi
import com.example.jsoncomparison.data.model.FreeAccountKS
import com.example.jsoncomparison.data.model.PremiumAccountMoshi
import com.example.jsoncomparison.data.model.deserializeWithKotlinSerialization
import com.example.jsoncomparison.data.model.deserializeWithMoshi
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UserDeserializationTest {

    @Test
    fun moshi_deserializes_premium_account_correctly() {
        val json = """
            {
              "user_id":"usr_12345",
              "username":"john_doe",
              "email":"john@example.com",
              "account":{
                "type":"premium",
                "account_id":"acc_67890",
                "created_at":"2024-01-15T10:30:00Z",
                "subscription_tier":"gold",
                "renewal_date":"2025-01-15T10:30:00Z"
              }
            }
        """.trimIndent()

        val user = deserializeWithMoshi(json, TestMoshiProvider.moshi)

        assertEquals("john_doe", user.username)
        assertEquals("john@example.com", user.email)
        assertTrue(user.account is PremiumAccountMoshi)

        val account = user.account as PremiumAccountMoshi
        assertEquals("gold", account.subscriptionTier)
        assertEquals("2025-01-15T10:30:00Z", account.renewalDate)
    }

    @Test
    fun kotlin_serialization_deserializes_free_account_correctly() {
        val json = """
            {
              "user_id":"usr_99999",
              "username":"jane_smith",
              "email":"jane@example.com",
              "account":{
                "type":"free",
                "account_id":"acc_11111",
                "created_at":"2024-12-01T08:00:00Z",
                "trial_days_left":14
              }
            }
        """.trimIndent()

        val user = deserializeWithKotlinSerialization(json)

        assertEquals("jane_smith", user.username)
        assertTrue(user.account is FreeAccountKS)

        val account = user.account as FreeAccountKS
        assertEquals(14, account.trialDaysLeft)
    }

    @Test
    fun moshi_deserializes_enterprise_account_correctly() {
        val json = """
            {
              "user_id":"usr_88888",
              "username":"admin_corp",
              "email":"admin@bigcorp.com",
              "account":{
                "type":"enterprise",
                "account_id":"acc_22222",
                "created_at":"2023-06-15T12:00:00Z",
                "company_name":"Big Corp Inc.",
                "seat_count":500
              }
            }
        """.trimIndent()

        val user = deserializeWithMoshi(json, TestMoshiProvider.moshi)

        assertTrue(user.account is EnterpriseAccountMoshi)

        val account = user.account as EnterpriseAccountMoshi
        assertEquals("Big Corp Inc.", account.companyName)
        assertEquals(500, account.seatCount)
    }
}

object TestMoshiProvider {

    private val baseMoshi: Moshi by lazy {
        Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }
    val moshi: Moshi by lazy {
        Moshi.Builder()
            .add(AccountMoshiAdapter(baseMoshi))
            .add(KotlinJsonAdapterFactory())
            .build()
    }
}