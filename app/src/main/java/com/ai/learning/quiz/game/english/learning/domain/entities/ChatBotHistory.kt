package com.ai.learning.quiz.game.english.learning.domain.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

data class ChatBotHistory(
    val id: Int = 0,
    val input : String,
    val output : String,
    val timestamp: Long
)
