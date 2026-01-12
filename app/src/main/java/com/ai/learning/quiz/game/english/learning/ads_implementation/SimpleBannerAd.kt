package com.ai.learning.quiz.game.english.learning.ads_implementation

import android.app.Activity
import android.hardware.display.DisplayManager
import android.os.Build
import android.util.DisplayMetrics
import android.util.Log
import android.view.Display
import android.view.View
import android.widget.FrameLayout
import androidx.core.content.getSystemService
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.utils.InternetManager
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError


object SimpleBannerAd {

    private var isCurrentlyLoading: Boolean = false
    //private var bannerAdView: AdView? = null
    private const val adLog = "SimpleBannerAdLog"

    fun loadSimpleBannerAd(activity: Activity, adViewLayout: FrameLayout, bannerAdID: String,isAppPurchased : Boolean) {

        if (isCurrentlyLoading) {
            return
        }

        if (SubscriptionUtils.isUserSubscribed(activity)) {
            return
        }

        if (InternetManager.isInternetConnected(activity) && isAppPurchased) {

            isCurrentlyLoading = true
            loadAdMobSimpleBannerAd(activity, adViewLayout, bannerAdID)

        } else {

            adViewLayout.removeAllViews()
            adViewLayout.visibility = View.GONE
            Log.e(adLog, "SimpleBanner not loaded")

        }
    }

    private fun getSimpleBannerAdSize(activity: Activity, adViewLayout: FrameLayout): AdSize {
        var simpleBannerAdWidthPix: Float = adViewLayout.width.toFloat()
        val simpleBannerDensity = activity.resources.displayMetrics.density

        if (simpleBannerAdWidthPix == 0f) {

            simpleBannerAdWidthPix = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val bounds = activity.windowManager.currentWindowMetrics.bounds
                bounds.width().toFloat()
            } else {
                val display: Display? =
                    activity.getSystemService<DisplayManager>()?.getDisplay(Display.DEFAULT_DISPLAY)

                val outMetrics = DisplayMetrics()

                display?.getMetrics(outMetrics)
                outMetrics.widthPixels.toFloat()
            }

        }
        val width = (simpleBannerAdWidthPix / simpleBannerDensity).toInt()
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, width)
    }


    private fun loadAdMobSimpleBannerAd(
        activity: Activity, adViewLayout: FrameLayout, bannerAdID: String
    ) {
        var bannerAdView=AdView(activity)
        bannerAdView = AdView(activity).also {
            it.adUnitId = bannerAdID
            it.setAdSize(getSimpleBannerAdSize(activity, adViewLayout))
            it.loadAd(AdRequest.Builder().build())

            it.adListener = object : AdListener() {
                override fun onAdLoaded() {
                    super.onAdLoaded()

                    isCurrentlyLoading = false

                    adViewLayout.apply {
                        removeAllViews()
                        visibility = View.VISIBLE
                        addView(bannerAdView)
                    }

                    Log.d(adLog, "SimpleBanner loaded")

                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    super.onAdFailedToLoad(loadAdError)

                    adViewLayout.apply {
                        adViewLayout.removeAllViews()
                        adViewLayout.visibility = View.GONE
                    }

                    isCurrentlyLoading = false

                    Log.d(adLog, "SimpleBanner failed")
                }

                override fun onAdImpression() {
                    super.onAdImpression()

                    isCurrentlyLoading = false

                    Log.d(adLog, "SimpleBanner impression")

                }

            }

        }
    }


}