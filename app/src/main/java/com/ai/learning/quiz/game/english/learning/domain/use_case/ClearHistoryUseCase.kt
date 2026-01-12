package com.ai.learning.quiz.game.english.learning.domain.use_case

import com.ai.learning.quiz.game.english.learning.domain.repository.ChatBotHistoryRepository
import javax.inject.Inject

class ClearHistoryUseCase @Inject constructor(
    private val repository: ChatBotHistoryRepository
) {
    suspend operator fun invoke() {
        repository.clearHistory()
    }
}