package com.ai.learning.quiz.game.english.learning.ui.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityDrawerBinding
import com.ai.learning.quiz.game.english.learning.ui.dialogs.RateUsDialog

class DrawerActivity : AppCompatActivity() {

    private val binding : ActivityDrawerBinding by lazy { ActivityDrawerBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

         setContentView(binding.root)
//        SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
//            resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        binding.apply {
            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
            shareLl.setOnClickListener {
                this.let {
                    try {
                        val sendIntent = Intent()
                        sendIntent.action = Intent.ACTION_SEND
                        sendIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name))
                        sendIntent.putExtra(
                            Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=${packageName}"
                        )
                        sendIntent.type = "text/plain"
                        startActivity(sendIntent)
                    } catch (ex: Exception) {

                    }
                }
            }
            rateLl.setOnClickListener {
                val dialog = RateUsDialog.newInstance()

                dialog.show(supportFragmentManager, "rating_dialog")
            }
            privacyLl.setOnClickListener {
                try {
                    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://sites.google.com/view/aienglishlearning/home"))
                    startActivity(browserIntent)
                } catch (e: Exception) {
                    Log.e("TAG", "privacy: ${e.localizedMessage}")

                }
            }
        }
    }
}