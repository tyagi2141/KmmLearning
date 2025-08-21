package com.example.dailynews.data

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonPrimitive


@Serializable
data class Location(

    @SerialName("street") var street: Street? = Street(),
    @SerialName("city") var city: String? = null,
    @SerialName("state") var state: String? = null,
    @SerialName("country") var country: String? = null,
    //@SerialName("postcode"    ) var postcode    : String?         = "",
    @SerialName("coordinates") var coordinates: Coordinates? = Coordinates(),
    @SerialName("timezone") var timezone: Timezone? = Timezone(),
    @Serializable(with = PostcodeSerializer::class) var postcode: String = "",


    )

object PostcodeSerializer : KSerializer<String> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("Postcode", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: String) {
        encoder.encodeString(value)
    }

    override fun deserialize(decoder: Decoder): String {
        return when (val jsonElement = (decoder as? JsonDecoder)?.decodeJsonElement()) {
            is JsonPrimitive -> {
                if (jsonElement.isString) {
                    jsonElement.content
                } else {
                    jsonElement.content // kotlinx.serialization will handle number.toString()
                }
            }

            else -> throw SerializationException("Expected JsonPrimitive for Postcode")
        }
    }
}
