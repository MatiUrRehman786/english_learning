package com.ai.learning.quiz.game.english.learning.di

import com.ai.learning.quiz.game.english.learning.data.mapper.ChatBotHistoryMapper
import com.ai.learning.quiz.game.english.learning.data.mapper.ChatRequestMapper
import com.ai.learning.quiz.game.english.learning.data.mapper.SpeechRequestMapper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MapperModule {

    @Provides
    @Singleton
    fun provideChatRequestMapper(): ChatRequestMapper {
        return ChatRequestMapper()
    }

    @Provides
    @Singleton
    fun provideSpeechRequestMapper(): SpeechRequestMapper {
        return SpeechRequestMapper()
    }

    @Provides
    @Singleton
    fun provideChatBotHistoryMapper(): ChatBotHistoryMapper {
        return ChatBotHistoryMapper()
    }
}