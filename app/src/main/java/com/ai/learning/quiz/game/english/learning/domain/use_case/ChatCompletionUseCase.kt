package com.ai.learning.quiz.game.english.learning.domain.use_case

import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.data.api_response.ChatCompletionResponse
import com.ai.learning.quiz.game.english.learning.domain.repository.OpenAiRepository
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ChatCompletionUseCase @Inject constructor(private val openAiRepository: OpenAiRepository) {

    suspend operator fun invoke(apiKey: String, messages: List<Message>): Flow<NetworkApiState<ChatCompletionResponse?>>{
        return openAiRepository.postRequestChatCompletion(apiKey, messages)
    }
}