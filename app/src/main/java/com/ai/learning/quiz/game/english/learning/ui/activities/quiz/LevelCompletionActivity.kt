package com.ai.learning.quiz.game.english.learning.ui.activities.quiz

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityLevelCompletionBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.MainActivity
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.LEVEL_NUMBER
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LevelCompletionActivity : AppCompatActivity() {

    private val binding : ActivityLevelCompletionBinding by lazy { ActivityLevelCompletionBinding.inflate(layoutInflater) }

    private var levelNumber = ""

    private var levelNumberInt = 1

    private var isForQuizLevel = true

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        setUpClickListener()

    }

    private fun init() {

        AppEvents.QUIZ_MODULE_SUCCESS_RESULT_ACTIVITY.postFirebaseEvent()

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }

        levelNumber = intent.extras?.getString(LEVEL_NUMBER).toString()
        isForQuizLevel = intent.extras?.getBoolean(IS_FOR_QUIZ_LEVEL) == true
        Log.d("DEV TAG", "init: levelNumber $levelNumber ")

        val input = levelNumber
        val numberString = input.replace(Regex("[^0-9]"), "")
        val number = numberString.toIntOrNull() ?: 1

        levelNumberInt = number+1

        binding.apply {
            levelNumberText.text = levelNumberInt.toString()
        }
        if (isForQuizLevel){
            saveUnlockedLevel(levelNumberInt.toString())

        }else{
            saveUnlockedLevelForGame(levelNumberInt.toString())
        }
    }


    private fun setUpClickListener(){

        binding.apply {
            homeButton.setOnClickListener {
                navigateToActivity(MainActivity::class.java)
                finish()
            }
            continueButton.setOnClickListener {
                if (isForQuizLevel){
                    val  bundle = Bundle()
                    bundle.putBoolean(IS_FOR_QUIZ_LEVEL,true)
                    navigateToActivity(QuizLevelActivity::class.java,bundle)
                    finish()
                }else{
                    val  bundle = Bundle()
                    bundle.putBoolean(IS_FOR_QUIZ_LEVEL,false)
                    navigateToActivity(QuizLevelActivity::class.java,bundle)
                    finish()

                }

            }
        }
    }
    private fun saveUnlockedLevel(level: String) {

        val sharedPreferences = getSharedPreferences("quiz_preferences", MODE_PRIVATE)
        val unlockedLevels = sharedPreferences.getStringSet("unlocked_levels", emptySet())?.toMutableSet() ?: mutableSetOf()
        unlockedLevels.add(level)
        val editor = sharedPreferences.edit()
        editor.putStringSet("unlocked_levels", unlockedLevels)
        editor.apply()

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