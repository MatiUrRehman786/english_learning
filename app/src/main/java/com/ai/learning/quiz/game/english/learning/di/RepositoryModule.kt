package com.ai.learning.quiz.game.english.learning.di

import com.ai.learning.quiz.game.english.learning.data.local.dao.ChatBotHistoryDao
import com.ai.learning.quiz.game.english.learning.data.mapper.ChatBotHistoryMapper
import com.ai.learning.quiz.game.english.learning.data.mapper.ChatRequestMapper
import com.ai.learning.quiz.game.english.learning.data.mapper.SpeechRequestMapper
import com.ai.learning.quiz.game.english.learning.data.network.OpenAiService
import com.ai.learning.quiz.game.english.learning.data.repository.ChatBotHistoryImplementation
import com.ai.learning.quiz.game.english.learning.data.repository.OpenAIRepositoryImplementation
import com.ai.learning.quiz.game.english.learning.domain.repository.ChatBotHistoryRepository
import com.ai.learning.quiz.game.english.learning.domain.repository.OpenAiRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideOpenAiRepository(openAiService: OpenAiService,chatRequestMapper: ChatRequestMapper,
                                speechRequestMapper: SpeechRequestMapper): OpenAiRepository{
        return OpenAIRepositoryImplementation(openAiService,speechRequestMapper,chatRequestMapper)
    }

    @Provides
    @Singleton
    fun bindTranslationHistoryRepository(translationHistoryDao: ChatBotHistoryDao,mapper: ChatBotHistoryMapper): ChatBotHistoryRepository{
        return ChatBotHistoryImplementation(translationHistoryDao,mapper)
    }

}