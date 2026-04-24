package server.session

import io.ktor.server.websocket.DefaultWebSocketServerSession
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import server.service.MessageService

class SessionHandler(
    private val messageService: MessageService
) {
    private val sessions = mutableSetOf<DefaultWebSocketServerSession>()
    private val mutex = Mutex()

    suspend fun handleSession(session: DefaultWebSocketServerSession) {
        println("Client connected")

        mutex.withLock {
            sessions.add(session)
        }

        try {
            for (frame in session.incoming) {
                if (frame is Frame.Text) {
                    val text = frame.readText()
                    messageService.handleMessage(text)
                    broadcast(text)
                }
            }
        } finally {
            mutex.withLock {
                sessions.remove(session)
            }
            println("Client disconnected")
        }
    }

    private suspend fun broadcast(message: String) {
        mutex.withLock {
            sessions.forEach {
                it.send(Frame.Text(message))
            }
        }
    }
}