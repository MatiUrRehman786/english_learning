package com.ai.learning.quiz.game.english.learning.utils

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class PurchasedPreference @Inject constructor(@ApplicationContext private var context: Context) {


    private val MY_PREFERENCS = "preference"
    var sp: SharedPreferences = context.getSharedPreferences(MY_PREFERENCS, Context.MODE_PRIVATE)


    fun putString(key: String, value: String): Boolean {
        val editor = sp.edit()
        editor.putString(key, value)
        return editor.commit()
    }

    fun putInt(key: String, value: Int): Boolean {
        val editor = sp.edit()
        editor.putInt(key, value)
        return editor.commit()
    }

    fun putLong(key: String, value: Long): Boolean {
        val editor = sp.edit()
        editor.putLong(key, value)
        return editor.commit()
    }

    fun getLong(key: String): Long {
        return sp.getLong(key, 0)
    }

    fun putBoolean(key: String, value: Boolean): Boolean {
        val editor = sp.edit()
        editor.putBoolean(key, value)
        return editor.commit()
    }


    fun getString(key: String): String {
        return sp.getString(key, "")!!
    }

    fun getInt(key: String): Int {
        return sp.getInt(key, 0)
    }

    fun getBoolean(key: String): Boolean {
        return sp.getBoolean(key, false)
    }

    fun setRemoteValuesForAds(key: String, value: String): Boolean {
        val editor = sp.edit()
        editor.putString(key, value)
        return editor.commit()
    }

    fun getRemoteValuesForAds(key: String): String {
        return sp.getString(key, "")!!
    }



}