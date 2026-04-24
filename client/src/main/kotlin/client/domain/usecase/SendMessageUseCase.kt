package client.domain.usecase

import client.domain.repository.MessageRepository
import domain.model.Message

class SendMessageUseCase(
    private val repository: MessageRepository
) {
    suspend operator fun invoke(message: Message) {
        repository.sendMessage(message)
    }
}