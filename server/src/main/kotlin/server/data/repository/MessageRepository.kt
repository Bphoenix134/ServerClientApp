package server.data.repository

import domain.model.Message

interface MessageRepository {
    fun sendMessage(message: Message)
}