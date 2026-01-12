package com.ai.learning.quiz.game.english.learning.domain.repository

import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import kotlinx.coroutines.flow.Flow

interface ChatBotHistoryRepository {

    suspend fun saveHistory(history: ChatBotHistory)
     fun getAllHistory(): Flow<List<ChatBotHistory>>
    suspend fun clearHistory()
}