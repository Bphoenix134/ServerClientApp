package data.mapper

import domain.model.Message
import data.dto.MessageDto

fun MessageDto.toDomain(): Message {
    return Message(
        timestamp = timestamp,
        message = message,
        clientId = clientId
    )
}

fun Message.toDto(): MessageDto {
    return MessageDto(
        timestamp = timestamp,
        message = message,
        clientId = clientId
    )
}