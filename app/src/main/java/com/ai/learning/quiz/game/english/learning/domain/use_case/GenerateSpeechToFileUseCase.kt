package com.ai.learning.quiz.game.english.learning.domain.use_case

import com.ai.learning.quiz.game.english.learning.domain.repository.OpenAiRepository
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import kotlinx.coroutines.flow.Flow
import okhttp3.ResponseBody
import javax.inject.Inject

class GenerateSpeechToFileUseCase @Inject constructor(private val openAiRepository: OpenAiRepository) {

    suspend operator fun invoke(apiKey: String, text: String, outputFilePath: String): Flow<NetworkApiState<ResponseBody?>>{
        return openAiRepository.generateSpeechToFile(apiKey,text,outputFilePath)
    }

}