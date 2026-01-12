package com.ai.learning.quiz.game.english.learning.utils.events

import android.os.Bundle
import android.util.Log
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.ktx.Firebase

object AppFireBaseEvent {

    fun String.postFirebaseEvent() {
        try {
            val eventFB: FirebaseAnalytics = Firebase.analytics
            val dbEventBundle= Bundle().also {
                it.putString(this, this)
                Log.e("DEV TAG", "postFirebaseEvent: Event name ${it}")

            }
            eventFB.logEvent(this, dbEventBundle)
        } catch (e: Exception) {
            Log.e("DEV TAG", "postFirebaseEvent: ${e.localizedMessage}")
        }
    }
}