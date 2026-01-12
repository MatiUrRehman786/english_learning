package com.ai.learning.quiz.game.english.learning.data.repository

import com.ai.learning.quiz.game.english.learning.data.local.dao.ChatBotHistoryDao
import com.ai.learning.quiz.game.english.learning.data.local.entities.ChatBotHistoryEntity
import com.ai.learning.quiz.game.english.learning.data.mapper.ChatBotHistoryMapper
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import com.ai.learning.quiz.game.english.learning.domain.repository.ChatBotHistoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ChatBotHistoryImplementation @Inject constructor(private val dao: ChatBotHistoryDao, private val mapper: ChatBotHistoryMapper) : ChatBotHistoryRepository {




    override suspend fun saveHistory(history: ChatBotHistory) {
        dao.insertTranslation(mapper.toEntity(history))
    }

    override fun getAllHistory(): Flow<List<ChatBotHistory>> {
        return dao.getAllTranslations()
            .map { entities -> entities.map { mapper.toDomain(it) }
            }
    }


    override suspend fun clearHistory() {
        dao.deleteAllTranslations()
    }
}