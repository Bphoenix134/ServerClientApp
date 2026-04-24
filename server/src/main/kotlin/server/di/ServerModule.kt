package server.di

import server.data.repository.InMemoryMessageRepository
import server.domain.usecase.HandleIncomingMessageUseCase
import server.network.WebSocketHandler
import server.session.SessionHandler
import server.service.MessageService

object ServerModule {
    private val repository = InMemoryMessageRepository()

    private val handleIncomingMessageUseCase = HandleIncomingMessageUseCase(repository)

    private val messageService = MessageService(handleIncomingMessageUseCase)

    private val sessionHandler = SessionHandler(messageService)

    val WebSocketHandler = WebSocketHandler(sessionHandler)
}