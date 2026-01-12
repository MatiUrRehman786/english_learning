package com.ai.learning.quiz.game.english.learning.ui.activities

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.InterstitialAdsAiLearning
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityMainBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.ai_bot.AiBotChatActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.ai_bot.AiBotVoiceActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.grammar.LanguageSelectionActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.quiz.QuizLevelActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.translator.TranslatorActivity
import com.ai.learning.quiz.game.english.learning.ui.dialogs.ExitDialog
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.InternetManager
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val binding : ActivityMainBinding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        setUpListeners()

    }

    private fun init(){

        AppEvents.HOME_ACTIVITY.postFirebaseEvent()
        if (purchasedPreference.getRemoteValuesForAds(AppConstants.INTERSTITIAL_AD_CONTROLLER) ==  "1"){
            InterstitialAdsAiLearning.loadInterstitialAdsAiLearning(this@MainActivity,
                getString(R.string.interstitial_ad_id), !SubscriptionUtils.isUserSubscribed(this@MainActivity),
                InternetManager.isInternetConnected(this)) {}
        }else{
            Log.e("DEV TAG", "INTERSTITIAL_AD_CONTROLLER is off")
        }

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }


    }

    private fun setUpListeners(){

        binding.apply {

            drawer.setOnClickListener {
                AppEvents.DRAWER_ACTIVITY.postFirebaseEvent()
                navigateToActivity(DrawerActivity::class.java)
            }
            bannerImage.setOnClickListener {
                AppEvents.PREMIUM_ACTIVITY.postFirebaseEvent()
                navigateToActivity(PremiumActivity::class.java)
            }

            aiTalkView.setOnClickListener {
                AppEvents.AI_TALK_ACTIVITY.postFirebaseEvent()
                if (purchasedPreference.getRemoteValuesForAds(AppConstants.INTERSTITIAL_AD_CONTROLLER) ==  "1"){
                    InterstitialAdsAiLearning.showAndLoadInterstitialAdsWithClickCounter(this@MainActivity,
                        getString(R.string.interstitial_ad_id)) {
                        navigateToActivity(AiBotVoiceActivity::class.java)
                    }
                }else{
                    navigateToActivity(AiBotVoiceActivity::class.java)
                }
            }

            aiChatView.setOnClickListener {
                AppEvents.AI_CHAT_ACTIVITY.postFirebaseEvent()
                if (purchasedPreference.getRemoteValuesForAds(AppConstants.INTERSTITIAL_AD_CONTROLLER) ==  "1"){
                    InterstitialAdsAiLearning.showAndLoadInterstitialAdsWithClickCounter(this@MainActivity,
                        getString(R.string.interstitial_ad_id)) {
                        navigateToActivity(AiBotChatActivity::class.java)
                    }
                }else{
                    navigateToActivity(AiBotChatActivity::class.java)
                }
            }

            gramerView.setOnClickListener {
                if (purchasedPreference.getRemoteValuesForAds(AppConstants.INTERSTITIAL_AD_CONTROLLER) ==  "1"){
                    InterstitialAdsAiLearning.showAndLoadInterstitialAdsWithClickCounter(this@MainActivity,
                        getString(R.string.interstitial_ad_id)) {
                        navigateToActivity(LanguageSelectionActivity::class.java)
                    }
                }else{
                    navigateToActivity(LanguageSelectionActivity::class.java)
                }
            }
            quizView.setOnClickListener {
//                InterstitialAdsAiLearning.showAndLoadInterstitialAdsAiLearning(this@MainActivity,
//                    getString(R.string.interstitial_ad_id)) {
                    val bundle = Bundle()
                    bundle.putBoolean(IS_FOR_QUIZ_LEVEL,true)
                    navigateToActivity(QuizLevelActivity::class.java,bundle)
       //         }
            }
            gameView.setOnClickListener {
//                InterstitialAdsAiLearning.showAndLoadInterstitialAdsAiLearning(this@MainActivity,
//                    getString(R.string.interstitial_ad_id)) {
                    val bundle = Bundle()
                    bundle.putBoolean(IS_FOR_QUIZ_LEVEL,false)
                    navigateToActivity(QuizLevelActivity::class.java,bundle)
  //              }
            }
            translatorView.setOnClickListener {
                navigateToActivity(TranslatorActivity::class.java)
            }

        }
    }



    override fun onBackPressed() {
        // super.onBackPressed()

        val dialog = ExitDialog.newInstance()
        dialog.setCallback {
           // finishAndRemoveTask()
            finishAffinity()
        }
        dialog.show(supportFragmentManager, "exit_dialog")
    }
}