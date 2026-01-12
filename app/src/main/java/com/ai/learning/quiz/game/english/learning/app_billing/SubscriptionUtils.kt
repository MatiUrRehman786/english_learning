package com.ai.learning.quiz.game.english.learning.app_billing

import android.content.Context
import android.content.SharedPreferences

object SubscriptionUtils {

     private const val PREFS_NAME = "app_prefs"
     private const val SUBSCRIPTION_KEY = "remove_ads"

    fun isUserSubscribed(context: Context): Boolean {
        val sharedPreferences: SharedPreferences =
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return sharedPreferences.getBoolean(SUBSCRIPTION_KEY, false)
    }


    fun saveSubscriptionStatus(context: Context,isSubscribed: Boolean) {
        val sharedPreferences: SharedPreferences =
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putBoolean(SUBSCRIPTION_KEY, isSubscribed)
        editor.apply()
    }
}
