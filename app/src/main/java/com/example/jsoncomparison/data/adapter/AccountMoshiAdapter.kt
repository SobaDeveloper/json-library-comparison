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

class AccountMoshiAdapter {

    @FromJson
    fun fromJson(reader: JsonReader): AccountMoshi {
        val jsonValue = reader.readJsonValue() as Map<*, *>
        val type = jsonValue["type"] as? String

        return when (type) {
            "free" -> {
                val moshi = Moshi.Builder().build()
                val adapter = moshi.adapter(FreeAccountMoshi::class.java)
                adapter.fromJsonValue(jsonValue)!!
            }
            "premium" -> {
                val moshi = Moshi.Builder().build()
                val adapter = moshi.adapter(PremiumAccountMoshi::class.java)
                adapter.fromJsonValue(jsonValue)!!
            }
            "enterprise" -> {
                val moshi = Moshi.Builder().build()
                val adapter = moshi.adapter(EnterpriseAccountMoshi::class.java)
                adapter.fromJsonValue(jsonValue)!!
            }
            else -> throw JsonDataException("Unknown account type: $type")
        }
    }

    @ToJson
    fun toJson(writer: JsonWriter, value: AccountMoshi?) {
        throw UnsupportedOperationException("Not implemented")
    }
}