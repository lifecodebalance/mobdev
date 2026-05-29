package io.github.mobdev.di

import android.content.Context
import androidx.room.Room
import io.github.mobdev.data.local.dao.ChannelDao
import io.github.mobdev.data.local.dao.MessageDao
import io.github.mobdev.data.local.database.ChatDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
    ): ChatDatabase {
        return Room.databaseBuilder(
            context,
            ChatDatabase::class.java,
            "chat_database",
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideMessageDao(
        database: ChatDatabase,
    ): MessageDao {
        return database.messageDao()
    }

    @Provides
    fun provideChannelDao(
        database: ChatDatabase,
    ): ChannelDao {
        return database.channelDao()
    }
}
