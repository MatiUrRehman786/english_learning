package com.ai.learning.quiz.game.english.learning.data.mapper



import com.ai.learning.quiz.game.english.learning.data.local.entities.ChatBotHistoryEntity
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import javax.inject.Inject

class ChatBotHistoryMapper @Inject constructor() {
    fun toEntity(domain: ChatBotHistory): ChatBotHistoryEntity {
        return ChatBotHistoryEntity(
            id = domain.id,
            input = domain.input,
            output = domain.output,
            timestamp = domain.timestamp
        )
    }

    fun toDomain(entity: ChatBotHistoryEntity): ChatBotHistory {
        return ChatBotHistory(
            id = entity.id,
            input = entity.input,
            output = entity.output,
             timestamp = entity.timestamp
        )
    }
}

