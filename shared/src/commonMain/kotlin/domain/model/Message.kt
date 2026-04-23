package domain.model

data class Message(
    val timestamp: Long,
    val message: String,
    val clientId: String?
)