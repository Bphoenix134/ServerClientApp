package client.presentation.vm

import client.data.network.WebSocketClient
import client.domain.usecase.SendMessageUseCase
import client.presentation.vm.state.ChatUiState
import client.presentation.vm.state.ConnectionState
import data.dto.MessageDto
import domain.model.Message
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import java.util.UUID

class ChatViewModel(
    private val sendMessageUseCase: SendMessageUseCase,
    private val socket: WebSocketClient
) {
    private val _state = MutableStateFlow(ChatUiState())
    val state = _state.asStateFlow()

    private val job = SupervisorJob()
    private val scope = CoroutineScope(job + Dispatchers.IO)

    private val clientId = UUID.randomUUID().toString()

    init {
        observeIncoming()
    }

    private fun observeIncoming() {
        scope.launch {
            socket.incoming.collect { json ->
                try {
                    val dto = Json.decodeFromString<MessageDto>(json)

                    val message = Message(
                        timestamp = dto.timestamp,
                        message = dto.message,
                        clientId = dto.clientId
                    )

                    val current = _state.value

                    _state.value = current.copy(
                        messages = current.messages + message
                    )

                } catch (e: Exception) {
                    _state.value = _state.value.copy(
                        connectionState = ConnectionState.ERROR
                    )
                }
            }
        }
    }

    fun onIpChange(value: String) {
        _state.value = _state.value.copy(ip = value)
    }

    fun onPortChange(value: String) {
        _state.value = _state.value.copy(port = value)
    }

    fun onTextChange(value: String) {
        _state.value = _state.value.copy(message = value)
    }

    fun connect() {
        scope.launch {
            _state.value = _state.value.copy(
                connectionState = ConnectionState.CONNECTING
            )
            try {
                val current = _state.value
                val portInt = current.port.toInt()

                socket.connect(
                    ip = current.ip,
                    port = portInt
                )

                _state.value = _state.value.copy(
                    connectionState = ConnectionState.CONNECTED
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    connectionState = ConnectionState.ERROR
                )
            }
        }
    }

    fun disconnect() {
        val current = _state.value

        if (current.connectionState != ConnectionState.CONNECTED) return

        scope.launch {
            socket.disconnect()

            _state.value = ChatUiState()
        }
    }

    fun send() {
        val current = _state.value
        if (current.message.isBlank()) return

        scope.launch {
            val message = Message(
                timestamp = System.currentTimeMillis(),
                message = current.message,
                clientId = clientId
            )

            sendMessageUseCase(message)

            _state.value = current.copy(message = "")
        }
    }

    fun clear() {
        job.cancel()
    }
}