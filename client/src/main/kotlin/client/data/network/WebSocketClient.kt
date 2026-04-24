package client.data.network

import data.dto.MessageDto
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class WebSocketClient {
    private val client = HttpClient(CIO) {
        install(WebSockets)
    }
    private var isConnected = false

    private var session: DefaultClientWebSocketSession? = null

    private val scope = CoroutineScope(Dispatchers.IO)

    private val _incoming = Channel<String>()
    val incoming = _incoming.receiveAsFlow()

    suspend fun connect(ip: String, port: Int) {
        if (isConnected) {
            println("Already connected")
            return
        }

        session = client.webSocketSession(
            host = ip,
            port = port,
            path = "/chat"
        )

        isConnected = true

        scope.launch {
            listen()
        }
    }

    private suspend fun listen() {
        val currentSession = session ?: return

        try {
            for (frame in currentSession.incoming) {
                if (frame is Frame.Text) {
                    _incoming.send(frame.readText())
                }
            }
        } catch (e: Exception) {
            println("Connection lost")
        } finally {
            isConnected = false
            session = null
            _incoming.close()
        }
    }

    suspend fun send(messageDto: MessageDto) {
        val messageJson = Json.encodeToString(messageDto)
        session?.send(Frame.Text(messageJson))
    }

    suspend fun disconnect() {
        session?.close()
        session = null
        isConnected = false
    }
}