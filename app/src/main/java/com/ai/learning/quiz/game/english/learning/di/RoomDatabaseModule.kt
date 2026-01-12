package com.ai.learning.quiz.game.english.learning.di

import android.content.Context
import androidx.room.Room
import com.ai.learning.quiz.game.english.learning.data.local.ChatBotHistoryDatabase
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomDatabaseModule {

    @Provides
    @Singleton
    fun provide(@ApplicationContext context: Context) = Room.databaseBuilder(
        context, ChatBotHistoryDatabase::class.java, DATABASE_NAME)
        .allowMainThreadQueries()
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    @Singleton
    fun provideDao(db: ChatBotHistoryDatabase) = db.translationHistoryDao()




}