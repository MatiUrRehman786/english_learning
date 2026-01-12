package com.ai.learning.quiz.game.english.learning.utils.lists

import android.content.Context
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.model_classes.CategoriesModel

object CategoriesList {

    fun setCategoriesList( context : Context) : ArrayList<CategoriesModel>{
        val categoriesList = arrayListOf(
            CategoriesModel(R.drawable.number_money, context.getString(R.string.number_and_money)),
            CategoriesModel(R.drawable.travel, context.getString(R.string.travel_directions)),
            CategoriesModel(R.drawable.greetings, context.getString(R.string.greetings)),
            CategoriesModel(R.drawable.common_expressions, context.getString(R.string.common_expressions)),
            CategoriesModel(R.drawable.location, context.getString(R.string.location)),
            CategoriesModel(R.drawable.phone, context.getString(R.string.phone_internet_mail)),
            CategoriesModel(R.drawable.time, context.getString(R.string.time_and_dates)),
            CategoriesModel(R.drawable.making_friends, context.getString(R.string.making_friends)),
            CategoriesModel(R.drawable.shopping, context.getString(R.string.shopping)),
        )

        return categoriesList
    }

}