package client.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class MessageDto(
    val timestamp: Long,
    val message: String,
    val clientId: String? = null
)
