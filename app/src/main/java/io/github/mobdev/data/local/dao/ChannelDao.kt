package io.github.mobdev.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.github.mobdev.data.local.entity.ChannelEntity

@Dao
interface ChannelDao {

    @Query("""
        SELECT * FROM channels
    """)
    suspend fun getChannels(): List<ChannelEntity>

    @Insert(
        onConflict = OnConflictStrategy.REPLACE
    )
    suspend fun insertChannels(
        channels: List<ChannelEntity>,
    )
}
