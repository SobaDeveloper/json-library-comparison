package com.example.jsoncomparison.data.adapter

import com.example.jsoncomparison.data.model.AccountMoshi
import com.example.jsoncomparison.data.model.EnterpriseAccountMoshi
import com.example.jsoncomparison.data.model.FreeAccountMoshi
import com.example.jsoncomparison.data.model.PremiumAccountMoshi
import com.squareup.moshi.FromJson
import com.squareup.moshi.JsonDataException
import com.squareup.moshi.JsonReader
import com.squareup.moshi.JsonWriter
import com.squareup.moshi.Moshi
import com.squareup.moshi.ToJson
import javax.inject.Inject

class AccountMoshiAdapter @Inject constructor(moshi: Moshi) {

    private val freeAdapter = moshi.adapter(FreeAccountMoshi::class.java)
    private val premiumAdapter = moshi.adapter(PremiumAccountMoshi::class.java)
    private val enterpriseAdapter = moshi.adapter(EnterpriseAccountMoshi::class.java)

    @FromJson
    fun fromJson(reader: JsonReader): AccountMoshi {
        val jsonValue = reader.readJsonValue() as? Map<*, *>
            ?: throw JsonDataException("Expected JSON object")

        val type = jsonValue["type"] as? String
            ?: throw JsonDataException("Missing 'type' field")

        return when (type) {
            "free" -> freeAdapter.fromJsonValue(jsonValue)
            "premium" -> premiumAdapter.fromJsonValue(jsonValue)
            "enterprise" -> enterpriseAdapter.fromJsonValue(jsonValue)
            else -> throw JsonDataException("Unknown account type: $type")
        } ?: throw JsonDataException("Failed to parse account type: $type")
    }

    @ToJson
    fun toJson(writer: JsonWriter, value: AccountMoshi?) {
        throw UnsupportedOperationException("Serialization not supported")
    }
}