package client.domain.repository

import domain.model.Message

interface MessageRepository {
    suspend fun sendMessage(message: Message)
}