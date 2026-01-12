package com.ai.learning.quiz.game.english.learning.ui.activities.quiz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityQuizLevelBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.model_classes.QuizLevel
import com.ai.learning.quiz.game.english.learning.ui.activities.game.GameActivity
import com.ai.learning.quiz.game.english.learning.ui.adapters.QuizLevelAdapter
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.LEVEL_NUMBER
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent

class QuizLevelActivity : AppCompatActivity() {

    private val binding : ActivityQuizLevelBinding by lazy { ActivityQuizLevelBinding.inflate(layoutInflater) }

    private var quizLevelList : ArrayList<QuizLevel> ? = null

    private var gameLevelList : ArrayList<QuizLevel> ? = null

    private var isForQuizLevel = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        setUpClickListener()

    }

    private fun init() {

        AppEvents.QUIZ_MODULE_LEVEL_ACTIVITY.postFirebaseEvent()

//        SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
//            resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        isForQuizLevel = intent.extras?.getBoolean(IS_FOR_QUIZ_LEVEL) == true

        if(!isForQuizLevel){
            binding.caption.text="GAME";
        }

        val unlockedLevels = getUnlockedLevels()
        val unlockedLevelsGame = getUnlockedLevelsForGame()

        quizLevelList = arrayListOf(
            QuizLevel("Level 01", !unlockedLevels.contains("1")),
            QuizLevel("Level 02", !unlockedLevels.contains("2")),
            QuizLevel("Level 03", !unlockedLevels.contains("3")),
            QuizLevel("Level 04", !unlockedLevels.contains("4")),
            QuizLevel("Level 05", !unlockedLevels.contains("5")),
            QuizLevel("Level 06", !unlockedLevels.contains("6")),
            QuizLevel("Level 07", !unlockedLevels.contains("7")),
            QuizLevel("Level 08", !unlockedLevels.contains("8")),
            QuizLevel("Level 09", !unlockedLevels.contains("9")),
            QuizLevel("Level 10", !unlockedLevels.contains("10")),
            QuizLevel("Level 11", !unlockedLevels.contains("11")),
            QuizLevel("Level 12", !unlockedLevels.contains("12")),
        )
        gameLevelList = arrayListOf(
            QuizLevel("Level 01", !unlockedLevelsGame.contains("1")),
            QuizLevel("Level 02", !unlockedLevelsGame.contains("2")),
            QuizLevel("Level 03", !unlockedLevelsGame.contains("3")),
            QuizLevel("Level 04", !unlockedLevelsGame.contains("4")),
        )

        if (isForQuizLevel){
            binding.levelRv.adapter = QuizLevelAdapter(quizLevelList!!) { quizLevel ->
                val bundle = Bundle()
                bundle.putString(LEVEL_NUMBER, quizLevel.level)
                navigateToActivity(QuizActivity::class.java, bundle)
                finish()
            }
        }else{
            binding.levelRv.adapter = QuizLevelAdapter(gameLevelList!!) { quizLevel ->
                val bundle = Bundle()
                bundle.putString(LEVEL_NUMBER, quizLevel.level)
                navigateToActivity(GameActivity::class.java, bundle)
                finish()
            }
        }

    }


    private fun setUpClickListener(){
        binding.apply {
            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }

    private fun saveUnlockedLevels(unlockedLevels: Set<String>) {
        val sharedPreferences = getSharedPreferences("quiz_preferences", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putStringSet("unlocked_levels", unlockedLevels)
        editor.apply()
    }

    private fun getUnlockedLevels(): Set<String> {

        val sharedPreferences = getSharedPreferences("quiz_preferences", MODE_PRIVATE)
        val unlockedLevels = sharedPreferences.getStringSet("unlocked_levels", null)
        return if (unlockedLevels.isNullOrEmpty()) {
            saveUnlockedLevels(setOf("1"))
            setOf("1")
        } else {
            unlockedLevels
        }

    }

    private fun saveUnlockedLevelsForGame(unlockedLevels: Set<String>) {

        val sharedPreferences = getSharedPreferences("quiz_preferences", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putStringSet("unlocked_levels_game", unlockedLevels)
        editor.apply()

    }

    private fun getUnlockedLevelsForGame(): Set<String> {

        val sharedPreferences = getSharedPreferences("quiz_preferences", MODE_PRIVATE)
        val unlockedLevels = sharedPreferences.getStringSet("unlocked_levels_game", null)
        return if (unlockedLevels.isNullOrEmpty()) {
            saveUnlockedLevelsForGame(setOf("1"))
            setOf("1")
        } else {
            unlockedLevels
        }

    }

}