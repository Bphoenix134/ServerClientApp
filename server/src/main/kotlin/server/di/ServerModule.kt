package server.di

import server.data.repository.InMemoryMessageRepository
import server.network.WebSocketHandler
import server.session.SessionHandler
import server.service.MessageService

object ServerModule {
    private val repository = InMemoryMessageRepository()

    private val messageService = MessageService(repository)

    private val sessionHandler = SessionHandler(messageService)

    val WebSocketHandler = WebSocketHandler(sessionHandler)
}