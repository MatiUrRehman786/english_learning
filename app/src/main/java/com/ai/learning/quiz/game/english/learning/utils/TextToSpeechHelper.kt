package com.ai.learning.quiz.game.english.learning.utils

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TextToSpeechHelper @Inject constructor(@ApplicationContext private val context: Context) {

    private var textToSpeech: TextToSpeech? = null
    private var isInitialized = false


    fun initialize(onInitListener: TextToSpeech.OnInitListener) {
        if (textToSpeech == null) {
            textToSpeech = TextToSpeech(context) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    isInitialized = true
                    onInitListener.onInit(status)
                }
            }
        }
    }

    // Speak the given text
    fun speak(text: String, queueMode: Int = TextToSpeech.QUEUE_FLUSH, params: Bundle? = null) {
        if (isInitialized && textToSpeech != null) {
            textToSpeech?.speak(text, queueMode, params, null)
        }
    }

    // Stop TextToSpeech
    fun stop() {
        textToSpeech?.stop()
    }

    // Shut down TextToSpeech
    fun shutdown() {
        textToSpeech?.shutdown()
        textToSpeech = null
        isInitialized = false
    }

    // Set the language for TextToSpeech
    fun setLanguage(locale: Locale): Int {
        return textToSpeech?.setLanguage(locale) ?: TextToSpeech.LANG_MISSING_DATA
    }

    // Check if TextToSpeech is initialized
    fun isInitialized(): Boolean {
        return isInitialized
    }
}
