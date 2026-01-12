package com.ai.learning.quiz.game.english.learning.data.mapper

import com.ai.learning.quiz.game.english.learning.data.api_request.ChatRequest
import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatMessageEntity
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatRequestEntity
import javax.inject.Inject

class ChatRequestMapper @Inject constructor() {

    fun toEntity(domain: ChatRequest): ChatRequestEntity {
        return ChatRequestEntity(
            model = domain.model,
            messages = domain.messages.map { toEntity(it) }
        )
    }

    fun toDomain(entity: ChatRequestEntity): ChatRequest {
        return ChatRequest(
            model = entity.model,
            messages = entity.messages.map { toDomain(it) }
        )
    }

    private fun toEntity(domain: Message): ChatMessageEntity {
        return ChatMessageEntity(
            role = domain.role,
            content = domain.content
        )
    }

    private fun toDomain(entity: ChatMessageEntity): Message {
        return Message(
            role = entity.role,
            content = entity.content
        )
    }
}