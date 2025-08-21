package com.example.dailynews.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RandomUserApiResponse(
    @SerialName("info")
    val info: Info,
    @SerialName("results")
    val results: List<RandomUser>
)