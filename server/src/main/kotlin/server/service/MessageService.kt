package server.service

import kotlinx.serialization.json.Json
import server.data.dto.MessageDto
import server.data.mapper.toDomain
import server.data.repository.MessageRepository

class MessageService(
    private val repository: MessageRepository
) {
    fun handleMessage(messageJson: String) {
        try {
            val dto = Json.decodeFromString<MessageDto>(messageJson)
            val message = dto.toDomain()

            repository.sendMessage(message)

            println("[${message.timestamp}] ${message.clientId}: ${message.message}")

        } catch (e: Exception) {
            println("Error parsing message: ${e.message}")
        }
    }

    fun printAllMessage() {
        println("--- ALL MESSAGES ---")
        repository.getAllMessages().forEach { message ->
            println("[${message.timestamp}] ${message.clientId}: ${message.message}")
        }
    }
}