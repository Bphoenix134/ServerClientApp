package server.service

import data.dto.MessageDto
import data.mapper.toDomain
import kotlinx.serialization.json.Json
import server.domain.usecase.HandleIncomingMessageUseCase
import utils.formatTime

class MessageService(
    private val handleIncomingUseCase: HandleIncomingMessageUseCase
) {
    fun handleMessage(messageJson: String) {
        try {
            val dto = Json.decodeFromString<MessageDto>(messageJson)
            val message = dto.toDomain()

            handleIncomingUseCase(message)

            println("[${formatTime(message.timestamp)}] ${message.clientId}: ${message.message}")

        } catch (e: Exception) {
            println("Error parsing message: ${e.message}")
        }
    }
}