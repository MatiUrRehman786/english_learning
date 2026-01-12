package com.ai.learning.quiz.game.english.learning.ui.activities.game

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityGameResultBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.MainActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.quiz.QuizLevelActivity
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GAME_SCORE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.LEVEL_NUMBER
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent

class GameResultActivity : AppCompatActivity() {

    private val binding : ActivityGameResultBinding by lazy { ActivityGameResultBinding.inflate(layoutInflater) }

    private var gameScore = 0

    private var levelNumber = ""

    private var levelNumberInt = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        AppEvents.GAME_PLAYING_RESULT_ACTIVITY.postFirebaseEvent()

//        SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
//            resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))

        gameScore = intent.extras?.getInt(GAME_SCORE) ?: 0

        levelNumber = intent.extras?.getString(LEVEL_NUMBER).toString()

        Log.d("DEV TAG", "init: levelNumber $levelNumber ")

        val input = levelNumber
        val numberString = input.replace(Regex("[^0-9]"), "")
        val number = numberString.toIntOrNull() ?: 1

        levelNumberInt = number+1
        Log.d("DEV TAG", "gameScore   $gameScore ")

        binding.apply {
            scoreText.text = "Your Score $gameScore/5"

            if (gameScore > 3){
                saveUnlockedLevelForGame(levelNumberInt.toString())
            }else{
                Log.d("DEV TAG", "gameScore is not achieved $gameScore ")

            }

            playBt.setOnClickListener {
                val  bundle = Bundle()
                bundle.putBoolean(IS_FOR_QUIZ_LEVEL,false)
                navigateToActivity(QuizLevelActivity::class.java,bundle)
                finish()
            }
            homeBt.setOnClickListener {
                navigateToActivity(MainActivity::class.java)
                finish()
            }
        }



    }

    private fun saveUnlockedLevelForGame(level: String) {

        val sharedPreferences = getSharedPreferences("quiz_preferences", MODE_PRIVATE)
        val unlockedLevels = sharedPreferences.getStringSet("unlocked_levels_game", emptySet())?.toMutableSet() ?: mutableSetOf()
        unlockedLevels.add(level)
        val editor = sharedPreferences.edit()
        editor.putStringSet("unlocked_levels_game", unlockedLevels)
        editor.apply()

    }
}