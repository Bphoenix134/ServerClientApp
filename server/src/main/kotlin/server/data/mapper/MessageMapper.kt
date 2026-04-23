package server.data.mapper

import domain.model.Message
import server.data.dto.MessageDto

fun MessageDto.toDomain(): Message {
    return Message(
        timestamp = timestamp,
        message = message,
        clientId = clientId
    )
}