package com.ai.learning.quiz.game.english.learning.ads_implementation

import android.annotation.SuppressLint
import android.app.Activity
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.ai.learning.quiz.game.english.learning.utils.InternetManager
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

object InterstitialAdsAiLearning {

    private val interstitialAdsLog = "DEV TAG"
    private var mInterstitialAd: InterstitialAd? = null
    var isInterstitialAdShowingBoolean = false
    private var isInterstitialLoadingBoolean = false
    private var shouldGoForAdsBoolean = true
    private var nextAdsTimeValue = (12 * 1000).toLong()
    private val handlerTimer = Handler(Looper.getMainLooper())
    private var countDownTimer: CountDownTimer? = null
     var IS_INTERSTITIAL_AD_SHOWING = true
    private var clickCounter = 0

    @SuppressLint("VisibleForTests")
    fun loadInterstitialAdsAiLearning(
        activity: Activity?,
        admobInterstitialIds: String,
        isAppPurchased: Boolean,
        isInternetConnected: Boolean,
        callback: () -> Unit
    ) {
        activity?.let { mActivity ->
            if (isInternetConnected && isAppPurchased && !isInterstitialLoadingBoolean && admobInterstitialIds.isNotEmpty()) {
                if (mInterstitialAd == null) {
                    isInterstitialLoadingBoolean = true
                    InterstitialAd.load(
                        mActivity,
                        admobInterstitialIds,
                        AdRequest.Builder().build(),
                        object : InterstitialAdLoadCallback() {
                            override fun onAdFailedToLoad(adError: LoadAdError) {
                                Log.e(interstitialAdsLog, "InterstitialAdsAiLearning => onAdFailedToLoad")
                                isInterstitialLoadingBoolean = false
                                mInterstitialAd = null
                                callback()
                            }

                            override fun onAdLoaded(interstitialAd: InterstitialAd) {
                                Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdLoaded")
                                isInterstitialLoadingBoolean = false
                                mInterstitialAd = interstitialAd
                                callback()
                            }
                        })
                } else {
                    Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onPreloaded in case mInterstitialAd is not null")
                    callback()
                }
            } else {
                Log.e(
                    interstitialAdsLog,
                    " isAppPurchased = $isAppPurchased, isInternetConnected = $isInternetConnected :: case when isAppPurchased or no internet "
                )
                callback()

            }
        }
    }

    fun showInterstitialAdsAiLearningWithoutReload(activity: Activity?, callback: () -> Unit) {
        activity?.let { mActivity ->
            if (mInterstitialAd != null) {
                mInterstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d(
                            interstitialAdsLog,
                            "InterstitialAdsAiLearning => onAdDismissedFullScreenContent"
                        )
                        mInterstitialAd = null
                        callback()

                    }
                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.e(
                            interstitialAdsLog,
                            "InterstitialAdsAiLearning => onAdFailedToShowFullScreenContent"
                        )
                        callback()
                        mInterstitialAd = null
                    }
                    override fun onAdShowedFullScreenContent() {
                        Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdShowedFullScreenContent")
                        callback()
                        mInterstitialAd = null
                    }
                    override fun onAdImpression() {
                        Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdImpression")
                        callback()
                    }
                }
                mInterstitialAd?.show(mActivity)
            }
        }
    }

    fun showAndLoadInterstitialAdsAiLearning(
        activity: Activity?,
        admobInterstitialIds: String,
        callback: () -> Unit
    ) {
        activity?.let { mActivity ->
            if (mInterstitialAd != null && admobInterstitialIds.isNotEmpty() && shouldGoForAdsBoolean) {
                mInterstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdDismissedFullScreenContent")
                        isInterstitialAdShowingBoolean = false
                        loadAgainInterstitialAdsAiLearning(mActivity, admobInterstitialIds)
                        handlerTimerForNextAd()
                        callback()
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.e(
                            interstitialAdsLog,
                            "InterstitialAdsAiLearning => onAdFailedToShowFullScreenContent"
                        )
                        callback()
                        mInterstitialAd = null
                        isInterstitialAdShowingBoolean = false

                    }

                    override fun onAdShowedFullScreenContent() {
                        Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdShowedFullScreenContent")
                        mInterstitialAd = null
                        isInterstitialAdShowingBoolean = true

                    }

                    override fun onAdImpression() {
                        Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdImpression")
                    }
                }
                mInterstitialAd?.show(mActivity)
            } else {
                Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => else case of showAndLoadInterstitialAdsAiLearning ")
                callback()
            }
        }
    }


    fun showAndLoadInterstitialAdsWithClickCounter(mActivity: Activity?, admobInterstitialId: String, callback: () -> Unit) {
        if (mActivity == null) {
            callback()
            return
        }

        // Increment click counter and check logic
        clickCounter++
        Log.d(interstitialAdsLog, "clickCounter => $clickCounter")

        if (clickCounter == 1 || (clickCounter > 1 && (clickCounter - 1) % 3 == 0)) {
            // Attempt to show the ad
            if (mInterstitialAd != null) {
                mInterstitialAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
                    override fun onAdDismissedFullScreenContent() {
                        Log.d(interstitialAdsLog, "Ad dismissed")
                        mInterstitialAd = null
                        loadAgainInterstitialAdsAiLearning(mActivity, admobInterstitialId)
                        callback()
                    }

                    override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                        Log.e(interstitialAdsLog, "Failed to show ad: ${adError.message}")
                        mInterstitialAd = null
                        callback()
                    }

                    override fun onAdShowedFullScreenContent() {
                        Log.d(interstitialAdsLog, "Ad shown")
                        mInterstitialAd = null
                    }
                }
                mInterstitialAd?.show(mActivity)
            } else {
                Log.d(interstitialAdsLog, "Ad not ready, loading next ad")
                loadAgainInterstitialAdsAiLearning(mActivity, admobInterstitialId)
                callback()
            }
        } else {
            Log.d(interstitialAdsLog, "Ad skipped based on click logic")
            callback()
        }
    }


    @SuppressLint("VisibleForTests")
    private fun loadAgainInterstitialAdsAiLearning(
        activity: Activity?,
        admobInterstitialIds: String
    ) {
        activity?.let { mActivity ->
            if (mInterstitialAd == null && !isInterstitialLoadingBoolean) {
                isInterstitialLoadingBoolean = true
                InterstitialAd.load(
                    mActivity,
                    admobInterstitialIds,
                    AdRequest.Builder().build(),
                    object : InterstitialAdLoadCallback() {
                        override fun onAdFailedToLoad(adError: LoadAdError) {
                            Log.e(
                                interstitialAdsLog,
                                "InterstitialAdsAiLearning => onAdFailedToLoad: $adError"
                            )
                            isInterstitialLoadingBoolean = false
                            mInterstitialAd = null
                        }

                        override fun onAdLoaded(interstitialAd: InterstitialAd) {
                            Log.d(interstitialAdsLog, "InterstitialAdsAiLearning => onAdLoaded")
                            isInterstitialLoadingBoolean = false
                            mInterstitialAd = interstitialAd

                        }
                    })
            }
        }
    }

    fun isInterstitialAdsAiLearningLoaded(): Boolean {
        return mInterstitialAd != null
    }

    fun dismissInterstitialAdsAiLearning() {
        mInterstitialAd = null
    }

    fun handlerTimerForNextAd() {
        shouldGoForAdsBoolean = false
        Log.d("ConstantAdsLoadAds", "shouldGoForAdsBoolean onTimeStart: " + false)
        handlerTimer.postDelayed(
            kotlinx.coroutines.Runnable {
                shouldGoForAdsBoolean = true
                Log.d("ConstantAdsLoadAds", "shouldGoForAdsBoolean onTimeComplete: " + true)
            },
            nextAdsTimeValue
        )
    }


}