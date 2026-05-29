package io.github.mobdev.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import io.github.mobdev.data.local.dao.ChannelDao
import io.github.mobdev.data.local.dao.MessageDao
import io.github.mobdev.data.local.entity.ChannelEntity
import io.github.mobdev.data.local.entity.MessageEntity

@Database(
    entities = [
        MessageEntity::class,
        ChannelEntity::class,
    ],
    version = 2,
    exportSchema = false,
)
abstract class ChatDatabase : RoomDatabase() {

    abstract fun messageDao(): MessageDao

    abstract fun channelDao(): ChannelDao
}
