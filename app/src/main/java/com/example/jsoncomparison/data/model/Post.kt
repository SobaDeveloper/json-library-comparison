package com.example.jsoncomparison.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Moshi
//@JsonClass(generateAdapter = true)
//data class Post(
//    @Json(name = "userId") val userId: Int,
//    @Json(name = "id") val id: Int,
//    @Json(name = "title") val title: String,
//    @Json(name = "body") val body: String
//)

@Serializable
data class Post(
    @SerialName("userId")
    val userId: Int,
    @SerialName("id")
    val id: Int,
    @SerialName("title")
    val title: String,
    @SerialName("body")
    val body: String
)