package server.session

import io.ktor.server.websocket.DefaultWebSocketServerSession
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import server.service.MessageService

class  SessionHandler(
    private val messageService: MessageService
) {
    suspend fun handleSession(session: DefaultWebSocketServerSession) {
        println("Client connected")

        try {
            for (frame in session.incoming) {
                if (frame is Frame.Text) {
                    messageService.handleMessage(frame.readText())
                }
            }
        } finally {
            println("Client disconnected")
        }
    }
}