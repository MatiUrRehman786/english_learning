package com.ai.learning.quiz.game.english.learning.domain.use_case
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import com.ai.learning.quiz.game.english.learning.domain.repository.ChatBotHistoryRepository
import javax.inject.Inject

class SaveChatBotHistoryUseCase  @Inject constructor(
    private val repository: ChatBotHistoryRepository
) {
    suspend operator fun invoke(history: ChatBotHistory) {
        repository.saveHistory(history)
    }
}