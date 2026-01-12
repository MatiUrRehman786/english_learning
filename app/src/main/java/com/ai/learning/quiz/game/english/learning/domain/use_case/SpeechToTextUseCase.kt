package com.ai.learning.quiz.game.english.learning.domain.use_case

import com.ai.learning.quiz.game.english.learning.data.api_response.SpeechToTextResponse
import com.ai.learning.quiz.game.english.learning.domain.repository.OpenAiRepository
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SpeechToTextUseCase @Inject constructor(private val openAiRepository: OpenAiRepository) {

    suspend operator fun invoke(apiKey: String, filePath: String) : Flow<NetworkApiState<SpeechToTextResponse?>> {
       return openAiRepository.postSpeechToText(apiKey, filePath)
    }

}