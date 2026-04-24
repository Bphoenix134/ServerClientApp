package client.data.repository

import client.data.mapper.toDto
import client.data.network.WebSocketClient
import client.domain.repository.MessageRepository
import domain.model.Message

class MessageRepositoryImpl(
    private val socket: WebSocketClient
) : MessageRepository {

    override suspend fun sendMessage(message: Message) {
        socket.send(message.toDto())
    }
}