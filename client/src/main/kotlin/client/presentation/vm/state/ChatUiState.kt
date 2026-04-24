package client.presentation.vm.state

import domain.model.Message

data class ChatUiState(
    val ip: String = "127.0.0.1",
    val port: String = "8080",
    val message: String = "",
    val connectionState: ConnectionState = ConnectionState.DISCONNECTED,
    val messages: List<Message> = emptyList()
)
