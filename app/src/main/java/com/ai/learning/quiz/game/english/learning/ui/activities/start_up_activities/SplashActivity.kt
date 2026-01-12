package com.ai.learning.quiz.game.english.learning.ui.activities.start_up_activities

import android.annotation.SuppressLint
import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ai.learning.quiz.game.english.learning.BuildConfig
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.AppOpenSplashAd
import com.ai.learning.quiz.game.english.learning.ads_implementation.AppOpenSplashAd.Companion.appOpenSplashSplashAd
import com.ai.learning.quiz.game.english.learning.ads_implementation.consent_work.AiLearningAppConsentManager
import com.ai.learning.quiz.game.english.learning.ads_implementation.consent_work.AiLearningAppConsentResponse
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.application.AiLearningApplication
import com.ai.learning.quiz.game.english.learning.databinding.ActivitySplashBinding
import com.ai.learning.quiz.game.english.learning.extensions.invisible
import com.ai.learning.quiz.game.english.learning.extensions.visible
import com.ai.learning.quiz.game.english.learning.ui.activities.MainActivity
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_SHOW_ON_BOARDINGS
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import com.google.android.gms.ads.MobileAds
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    private val binding : ActivitySplashBinding by lazy { ActivitySplashBinding.inflate(layoutInflater) }

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    private var boolOnBoardings = false

    private var appOpenSplashAd: AppOpenSplashAd ?= null

    private val aiLearningAppConsentManager by lazy { AiLearningAppConsentManager(this) }

    private var handler : Handler ?= null

    private var isCompleted: Boolean = false

    private var isAppOpenLoaded: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(binding.root)
        init()
        fetchRemoteConfigValues()

    }

    private fun init(){
        AppEvents.SPLASH_ACTIVITY.postFirebaseEvent()
        boolOnBoardings = purchasedPreference.getBoolean(IS_SHOW_ON_BOARDINGS)
        handler = Handler(Looper.getMainLooper())
        appOpenSplashAd = AppOpenSplashAd(application as AiLearningApplication)
        binding.animation.speed = 3.0f
    }


    private fun fetchRemoteConfigValues(){

        val aiEngLearningFRC = FirebaseRemoteConfig.getInstance()

        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(25)
            .build()

        aiEngLearningFRC.setConfigSettingsAsync(configSettings)

        aiEngLearningFRC.fetchAndActivate()
            .addOnCompleteListener(this@SplashActivity) { task ->

                if (task.isSuccessful) {
                    val appOpenSplashAdController = aiEngLearningFRC.getString("app_open_splash_ad_controller")
                    Log.d("DEV TAG", "fetchRemoteConfigValues: appOpenSplashAdController $appOpenSplashAdController")
                    if (appOpenSplashAdController.isNotEmpty()) {
                        purchasedPreference.setRemoteValuesForAds(AppConstants.APP_OPEN_SPLASH_AD_CONTROLLER,appOpenSplashAdController)
                    }
                    val interstitialAdController = aiEngLearningFRC.getString("interstitial_ad_controller")
                    Log.d("DEV TAG", "fetchRemoteConfigValues: interstitialAdController $interstitialAdController")

                    if (interstitialAdController.isNotEmpty()) {
                        purchasedPreference.setRemoteValuesForAds(AppConstants.INTERSTITIAL_AD_CONTROLLER,interstitialAdController)
                    }
                    val bannerAdController = aiEngLearningFRC.getString("banner_ad_controller")
                    Log.d("DEV TAG", "fetchRemoteConfigValues: bannerAdController $bannerAdController")

                    if (bannerAdController.isNotEmpty()) {
                        purchasedPreference.setRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER,bannerAdController)
                    }
                    showConsent()

                }else{
                    showConsent()
                }
            }

    }

    private fun showConsent() {
        when (BuildConfig.DEBUG) {
            true -> aiLearningAppConsentManager.initDebugConsent(mOnConsentResponse = onConsentResponse)
            false -> aiLearningAppConsentManager.initReleaseConsent(mOnConsentResponse = onConsentResponse)
        }
    }

    private val onConsentResponse = object : AiLearningAppConsentResponse {
        override fun onConsentResponse(errorMessage: String?) {
            errorMessage?.let {
                Log.e("TAG", "onResponse: Error: $it")
            }
            MobileAds.initialize(this@SplashActivity) {
                Log.d("TAG", "onConsentResponse: ${it}")
                if (!SubscriptionUtils.isUserSubscribed(this@SplashActivity)){
                    if (purchasedPreference.getRemoteValuesForAds(AppConstants.APP_OPEN_SPLASH_AD_CONTROLLER) ==  "1"){
                        loadAppOpenSplashAd()
                    }else{
                        Log.e("DEV TAG", "APP_OPEN_SPLASH_AD_CONTROLLER is off")
                    }

                }else{
                    Log.e("DEV TAG", "onConsentResponse: App is purchased")
                }
            }

            setUpSplashTimer()

        }

        override fun onConsentPolicyRequired(isRequired: Boolean) {
            Log.d("TAG", "onPolicyRequired: Is-Required: $isRequired")
        }

    }


    private fun loadAppOpenSplashAd(){
        appOpenSplashAd?.loadAdAppOpenSplash(
            this@SplashActivity,
            getString(R.string.app_open_splash_id)
        ) {
            if (it) {

                if (!isCompleted) {
                    isAppOpenLoaded = true
                    appOpenSplashAd?.showAppOpenAdIfAvailable(this) {

                        isCompleted = true
                        navigateToNextActivity()

                    }
                }

            } else {

                isCompleted = true

                navigateToNextActivity()

            }
        }
    }

    private fun setUpSplashTimer(){

        handler?.postDelayed({
            if (appOpenSplashSplashAd == null && !isCompleted) {
                isCompleted = true
                navigateToNextActivity()
            }
        }, 9000)

    }

    private fun navigateToNextActivity(){

        handler?.removeCallbacksAndMessages(null)
        binding.contentCll.invisible()
        binding.adShowVisibilityView.visible()
        CoroutineScope(Dispatchers.Main).launch {
            delay(10)
            val options = ActivityOptions.makeCustomAnimation(this@SplashActivity,
                android.R.anim.fade_in, android.R.anim.fade_out)
            if (boolOnBoardings){
                startActivity(Intent(this@SplashActivity,MainActivity::class.java),options.toBundle())
                finish()
            }else{
                startActivity(Intent(this@SplashActivity,OnBoardingOneActivity::class.java),options.toBundle())
                finish()
            }
        }

    }

}