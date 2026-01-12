package com.ai.learning.quiz.game.english.learning.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.ai.learning.quiz.game.english.learning.data.local.entities.ChatBotHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatBotHistoryDao {
    @Insert
    suspend fun insertTranslation(history: ChatBotHistoryEntity)

    @Query("SELECT * FROM chat_bot_history ORDER BY timestamp DESC")
     fun getAllTranslations(): Flow<List<ChatBotHistoryEntity>>

    @Query("DELETE FROM chat_bot_history")
    suspend fun deleteAllTranslations()


}