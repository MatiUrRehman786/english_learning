package com.ai.learning.quiz.game.english.learning.ads_implementation

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.LifecycleObserver
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.application.AiLearningApplication
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd


import java.util.*


class AppOpenSplashAd(private val application: AiLearningApplication) :
    Application.ActivityLifecycleCallbacks, LifecycleObserver {

    init {
        this.application.registerActivityLifecycleCallbacks(this)
      //  ProcessLifecycleOwner.get().lifecycle.addObserver(this)
    }

    private var selectedActivity: Activity? = null


     companion object{
         var appOpenSplashSplashAd: AppOpenAd? = null
     }
    private var isAppOpenSplashLoading = false
    var isShowingAd = false

    private var loadTime: Long = 0

    fun loadAdAppOpenSplash(context: Context, appOpenSplashID: String, loadAdCallback: (isLoad:Boolean) -> Unit) {

        if (isAppOpenSplashLoading || isAdAvailable()) {
            return
        }
        if(SubscriptionUtils.isUserSubscribed(context)){

            loadAdCallback(false)
            return
        }

        isAppOpenSplashLoading = true
        val request = AdRequest.Builder().build()
        AppOpenAd.load(context,
            appOpenSplashID,
            request,
            AppOpenAd.APP_OPEN_AD_ORIENTATION_PORTRAIT,
            object : AppOpenAd.AppOpenAdLoadCallback() {

                override fun onAdLoaded(ad: AppOpenAd) {
                    appOpenSplashSplashAd = ad
                    isAppOpenSplashLoading = false
                    loadTime = Date().time
                    loadAdCallback(true)
                    Log.d("appOpenSplashLog", "App Open Splash onAdLoaded.")
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    isAppOpenSplashLoading = false
                    loadAdCallback(false)
                    Log.d("appOpenSplashLog", "App Open Splash onAdFailedToLoad: cause " + loadAdError.cause)
                }
            })
    }

    private fun wasLoadTimeLessThanNHoursAgo(numHours: Long = 4): Boolean {
        val dateDifference: Long = Date().time - loadTime
        val numMilliSecondsPerHour: Long = 3600000
        return dateDifference < numMilliSecondsPerHour * numHours
    }

    fun isAdAvailable(): Boolean {
        return appOpenSplashSplashAd != null && wasLoadTimeLessThanNHoursAgo()
    }

    fun showAppOpenAdIfAvailable(activity: Activity, showAdCallbacks: () -> Unit) {
        if (isShowingAd) {
            Log.d("appOpenSplashLog", "App Open Splash The app open ad is already showing.")
            return
        }

        if (!isAdAvailable()) {
            Log.d("appOpenSplashLog", "App Open Splash The app open ad is not ready yet.")
            loadAdAppOpenSplash(activity, activity.getString(R.string.app_open_splash_id)) { }
            return
        }

        Log.d("appOpenSplashLog", "App Open Splash Will show ad.")

        appOpenSplashSplashAd!!.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                appOpenSplashSplashAd = null
                isShowingAd = false
                Log.d("appOpenSplashLog", "App Open Splash onAdDismissedFullScreenContent.")
                showAdCallbacks()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                appOpenSplashSplashAd = null
                isShowingAd = false
                Log.d(
                    "appOpenSplashLog",
                    "App Open Splash onAdFailedToShowFullScreenContent: " + adError.message
                )
                showAdCallbacks()
            }
            override fun onAdShowedFullScreenContent() {
                Log.d("appOpenSplashLog", "App Open Splash onAdShowedFullScreenContent.")
            }
        }
        isShowingAd = true
        appOpenSplashSplashAd!!.show(activity)


    }

    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}

    override fun onActivityStarted(activity: Activity) {
        if (!isShowingAd) {
            selectedActivity = activity
        }
    }

    override fun onActivityResumed(activity: Activity) {}

    override fun onActivityPaused(activity: Activity) {}

    override fun onActivityStopped(activity: Activity) {}

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}

    override fun onActivityDestroyed(activity: Activity) {}
}