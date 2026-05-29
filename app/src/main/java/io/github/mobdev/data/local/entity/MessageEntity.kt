package io.github.mobdev.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey
    val id: String,

    val channel: String,

    val from: String,

    val type: String,

    val text: String?,

    val imagePath: String?,

    val timestamp: Long,
)
