package com.ai.learning.quiz.game.english.learning.ui.activities.quiz

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityQuizFailureBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.MainActivity
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.QUIZ_SCORE
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class QuizFailureActivity : AppCompatActivity() {

    private val binding : ActivityQuizFailureBinding by lazy { ActivityQuizFailureBinding.inflate(layoutInflater) }

    private var quizScore = 0

    @Inject
    lateinit var purchasedPreference : PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContentView(binding.root)

        AppEvents.QUIZ_MODULE_FAILURE_RESULT_ACTIVITY.postFirebaseEvent()

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }

        quizScore = intent.extras?.getInt(QUIZ_SCORE) ?: 0

        Log.d("DEV TAG", "onCreate: quizScore => $quizScore")

        binding.apply {
            scoreText.text = "$quizScore/5"

            homeButton.setOnClickListener {
                navigateToActivity(MainActivity::class.java)
                finish()
            }
            continueButton.setOnClickListener {
                val  bundle = Bundle()
                bundle.putBoolean(IS_FOR_QUIZ_LEVEL,true)
                navigateToActivity(QuizLevelActivity::class.java,bundle)
                finish()
            }
        }

    }
}