package io.github.mobdev.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.github.mobdev.data.local.entity.MessageEntity

@Dao
interface MessageDao {

    @Query(
        """
        SELECT * FROM messages
        WHERE channel = :channel
        ORDER BY id ASC
    """
    )
    suspend fun getMessages(
        channel: String,
    ): List<MessageEntity>

    @Insert(
        onConflict = OnConflictStrategy.REPLACE
    )
    suspend fun insertMessages(
        messages: List<MessageEntity>,
    )
}
