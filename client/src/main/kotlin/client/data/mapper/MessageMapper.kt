package client.data.mapper

import client.data.dto.MessageDto
import domain.model.Message

fun Message.toDto(): MessageDto {
    return MessageDto(
        timestamp = timestamp,
        message = message,
        clientId = clientId
    )
}