package server.data.repository

import domain.model.Message

class InMemoryMessageRepository: MessageRepository {

    private val messages = mutableListOf<Message>()

    override fun sendMessage(message: Message) {
        messages.add(message)
    }

    override fun getAllMessages(): List<Message> = messages
}