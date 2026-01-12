package com.ai.learning.quiz.game.english.learning.model_classes

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CategoriesModel(var categoryImage : Int? = null,var categoryTitle : String = "") : Parcelable