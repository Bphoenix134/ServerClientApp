package server.network

import io.ktor.server.websocket.DefaultWebSocketServerSession
import server.session.SessionHandler

class WebSocketHandler(
    private val sessionHandler: SessionHandler
) {
    suspend fun handle(session: DefaultWebSocketServerSession) {
        sessionHandler.handleSession(session)
    }
}