package com.ai.learning.quiz.game.english.learning.data.mapper

import com.ai.learning.quiz.game.english.learning.data.api_request.SpeechRequest
import com.ai.learning.quiz.game.english.learning.domain.entities.SpeechRequestEntity
import javax.inject.Inject

class SpeechRequestMapper @Inject constructor() {

    fun toRequest(entity: SpeechRequestEntity): SpeechRequest {
        return SpeechRequest(
            model = entity.model,
            input = entity.input,
            voice = entity.voice
        )
    }

    fun toEntity(request: SpeechRequest): SpeechRequestEntity {
        return SpeechRequestEntity(
            model = request.model,
            input = request.input,
            voice = request.voice
        )
    }
}
