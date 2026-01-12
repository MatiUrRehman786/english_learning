package com.ai.learning.quiz.game.english.learning.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_bot_history")
data class ChatBotHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int = 0,

    @ColumnInfo(name = "input")
    val input : String,

    @ColumnInfo(name = "output")
    val output : String,

    @ColumnInfo(name = "timestamp")
    val timestamp: Long
)
