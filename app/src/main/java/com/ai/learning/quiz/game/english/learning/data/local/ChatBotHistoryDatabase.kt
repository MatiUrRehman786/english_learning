package com.ai.learning.quiz.game.english.learning.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ai.learning.quiz.game.english.learning.data.local.entities.ChatBotHistoryEntity
import com.ai.learning.quiz.game.english.learning.data.local.dao.ChatBotHistoryDao

@Database(entities = [ChatBotHistoryEntity::class], version = 1)
abstract class ChatBotHistoryDatabase  : RoomDatabase() {
    abstract fun translationHistoryDao(): ChatBotHistoryDao

}