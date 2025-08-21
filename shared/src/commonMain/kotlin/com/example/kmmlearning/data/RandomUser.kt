package com.example.dailynews.data


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RandomUser(
    @SerialName("results") var results: ArrayList<Results> = arrayListOf(),
    @SerialName("info") var info: Info? = Info()
)