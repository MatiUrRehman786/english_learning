package com.ai.learning.quiz.game.english.learning.domain.use_case


import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import com.ai.learning.quiz.game.english.learning.domain.repository.ChatBotHistoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChatBotHistoryUseCase @Inject constructor(
    private val repository: ChatBotHistoryRepository
) {
     operator fun invoke(): Flow<List<ChatBotHistory>> {
        return repository.getAllHistory()
    }
}