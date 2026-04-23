package server.domain.usecase

import domain.model.Message
import server.data.repository.MessageRepository

class HandleIncomingMessageUseCase(
    private val repository: MessageRepository
) {
    operator fun invoke(message: Message) {
        repository.sendMessage(message)
    }
}