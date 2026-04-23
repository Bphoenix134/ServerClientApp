import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.routing.routing
import io.ktor.server.websocket.WebSockets
import io.ktor.server.websocket.webSocket
import server.di.ServerModule


fun main() {
    embeddedServer(Netty, port = 8080) {
        install(WebSockets)

        routing {
            webSocket("/chat") {
                ServerModule.WebSocketHandler.handle(this)
            }
        }
    }.start(wait = true)
}