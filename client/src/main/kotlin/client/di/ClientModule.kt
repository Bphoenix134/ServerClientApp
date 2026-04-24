package client.di

import client.data.network.WebSocketClient
import client.data.repository.MessageRepositoryImpl
import client.domain.repository.MessageRepository
import client.domain.usecase.SendMessageUseCase
import client.presentation.vm.ChatViewModel

object ClientModule {
    private val socket = WebSocketClient()

    private val repository = MessageRepositoryImpl(socket)

    private val sendMessageUseCase = SendMessageUseCase(repository)

    val viewModel = ChatViewModel(
        sendMessageUseCase = sendMessageUseCase,
        socket = socket
    )
}