package com.ai.learning.quiz.game.english.learning.ads_implementation.consent_work

import android.annotation.SuppressLint
import android.app.Activity
import android.provider.Settings
import android.util.Log
import com.google.android.ump.ConsentDebugSettings
import com.google.android.ump.ConsentInformation.ConsentStatus
import com.google.android.ump.ConsentInformation.PrivacyOptionsRequirementStatus
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException

class AiLearningAppConsentManager(private val activity: Activity) {

    private val mConsentInformation by lazy { UserMessagingPlatform.getConsentInformation(activity) }
    private var mOnConsentResponse: AiLearningAppConsentResponse? = null

    val mCanRequestAds: Boolean get() = mConsentInformation.canRequestAds()

    fun initDebugConsent(deviceId: String = getDeviceId(), mOnConsentResponse: AiLearningAppConsentResponse) {
        this.mOnConsentResponse = mOnConsentResponse
        val debugSettings = ConsentDebugSettings.Builder(activity)
            .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA)
            .addTestDeviceHashedId(deviceId)
            .build()

        val params = ConsentRequestParameters
            .Builder()
            .setConsentDebugSettings(debugSettings)
            .build()

        // Resetting to show everytime in debug mode for testing
      //  mConsentInformation.reset()
        requestConsent(params)
    }

    fun initReleaseConsent(mOnConsentResponse: AiLearningAppConsentResponse) {
        this.mOnConsentResponse = mOnConsentResponse
        val params = ConsentRequestParameters.Builder()
            .setTagForUnderAgeOfConsent(false)
            .build()
        requestConsent(params)
    }

    private fun requestConsent(params: ConsentRequestParameters) {
        mConsentInformation.requestConsentInfoUpdate(activity, params, {

            if (mConsentInformation.isConsentFormAvailable && mConsentInformation.consentStatus == ConsentStatus.REQUIRED) {
                Log.i("DEV TAG", "initConsent: Available & Required")
                loadConsentForm()
            } else {
                Log.i("DEV TAG", "initConsent: Neither Available nor Required")
                mOnConsentResponse?.onConsentResponse()
            }
        }, { error ->
            // Handle the error.
            Log.e("DEV TAG", "requestConsent: $error")
            mOnConsentResponse?.onConsentResponse(error.message)
        })
    }

    private fun loadConsentForm() {
        //  Must be called on the main thread.
        UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { formError ->
            formError?.let {
                mOnConsentResponse?.onConsentResponse(it.message)
            } ?: run {
                mOnConsentResponse?.onConsentResponse()
               // checkForPrivacyOptions()
            }
        }
    }

    private fun checkForPrivacyOptions() {
        val isRequired = mConsentInformation?.privacyOptionsRequirementStatus == PrivacyOptionsRequirementStatus.REQUIRED
        mOnConsentResponse?.onConsentPolicyRequired(isRequired)
    }

    @SuppressLint("HardwareIds")
    private fun getDeviceId(): String {
        return try {
            val androidId = Settings.Secure.getString(activity.contentResolver, Settings.Secure.ANDROID_ID)
            val digest = MessageDigest.getInstance("MD5")
            digest.update(androidId.toByteArray())
            val messageDigest = digest.digest()
            val hexString = StringBuffer()
            for (i in messageDigest.indices) hexString.append(
                java.lang.String.format("%02X", 0xFF and messageDigest[i].toInt())
            )
            hexString.toString().uppercase()
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
            ""
        }
    }
}