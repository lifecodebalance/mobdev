package io.github.mobdev.data.repository

import io.github.mobdev.data.local.dao.ChannelDao
import io.github.mobdev.data.local.dao.MessageDao
import io.github.mobdev.data.local.entity.ChannelEntity
import io.github.mobdev.data.remote.api.ChatApi
import io.github.mobdev.data.remote.dto.MessageDataDto
import io.github.mobdev.data.remote.dto.SendMessageRequestDto
import io.github.mobdev.data.remote.dto.TextDataDto
import io.github.mobdev.data.mappers.toDomain
import io.github.mobdev.data.mappers.toEntity
import io.github.mobdev.data.session.SessionManager
import io.github.mobdev.domain.model.Message
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor(
    private val api: ChatApi,
    private val sessionManager: SessionManager,
    private val messageDao: MessageDao,
    private val channelDao: ChannelDao,
) {
    suspend fun getChannels(): List<String> {
        return try {
            val remoteChannels = api.getChannels()

            channelDao.insertChannels(
                remoteChannels.map(::ChannelEntity)
            )
            remoteChannels

        } catch (e: Exception) {
            channelDao
                .getChannels()
                .map { it.name }
        }
    }

    suspend fun getMessages(
        channel: String,
        limit: Int = 20,
        lastKnownId: String? = null,
        reverse: Boolean = true,
    ): List<Message> {
        return try {
            val remoteMessages = api.getMessages(
                channel = channel,
                limit = limit,
                lastKnownId = lastKnownId,
                reverse = reverse,
            ).map {
                it.toDomain()
            }

            messageDao.insertMessages(
                remoteMessages.map { it.toEntity() }
            )
            remoteMessages

        } catch (e: Exception) {
            if (lastKnownId != null)
                throw e

            messageDao
                .getMessages(channel)
                .map { it.toDomain() }
                .reversed()
        }
    }

    suspend fun sendTextMessage(
        channel: String,
        text: String,
    ) {
        val username = sessionManager.username ?: error("No username")

        api.sendMessage(
            SendMessageRequestDto(
                from = username,
                to = channel,
                data = MessageDataDto(
                    text = TextDataDto(text),
                ),
            )
        )
    }
}
