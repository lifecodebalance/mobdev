package io.github.mobdev.data.mappers

import io.github.mobdev.data.local.entity.MessageEntity
import io.github.mobdev.data.remote.dto.MessageDto
import io.github.mobdev.domain.model.Message
import io.github.mobdev.domain.model.MessageContent

private const val TYPE_TEXT = "TEXT"
private const val TYPE_IMAGE = "IMAGE"

fun MessageDto.toDomain(): Message {
    val content = when {
        data.text != null -> MessageContent.Text(
            text = data.text.text,
        )

        data.image != null -> MessageContent.Image(
            imagePath = data.image.link,
        )

        else -> throw IllegalStateException("Unknown message type")
    }

    return Message(
        id = id,
        from = from,
        to = to,
        content = content,
        timestamp = time,
    )
}


fun Message.toEntity(): MessageEntity {
    val contentType = when (content) {
        is MessageContent.Text -> TYPE_TEXT
        is MessageContent.Image -> TYPE_IMAGE
    }
    return MessageEntity(
        id = id,
        channel = to,
        from = from,
        type = contentType,
        text = (content as? MessageContent.Text)?.text,
        imagePath = (content as? MessageContent.Image)?.imagePath,
        timestamp = timestamp,
    )
}

fun MessageEntity.toDomain(): Message {
    val content = when (type) {
        TYPE_TEXT -> MessageContent.Text(
            text = text.orEmpty(),
        )

        TYPE_IMAGE -> MessageContent.Image(
            imagePath = imagePath.orEmpty(),
        )

        else -> error("Unknown type")
    }

    return Message(
        id = id,
        from = from,
        to = channel,
        content = content,
        timestamp = timestamp,
    )
}
