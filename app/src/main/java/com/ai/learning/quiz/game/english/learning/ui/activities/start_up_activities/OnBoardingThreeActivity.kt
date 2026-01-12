package com.ai.learning.quiz.game.english.learning.ui.activities.start_up_activities

import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.ActivityOnBoardingThreeBinding
import com.ai.learning.quiz.game.english.learning.databinding.ActivityOnBoardingTwoBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.MainActivity
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_SHOW_ON_BOARDINGS
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class OnBoardingThreeActivity : AppCompatActivity() {

    private val binding : ActivityOnBoardingThreeBinding by lazy { ActivityOnBoardingThreeBinding.inflate(layoutInflater) }

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        setUpClickListener()

    }

    private fun setUpClickListener(){
        val options = ActivityOptions.makeCustomAnimation(this@OnBoardingThreeActivity,
            android.R.anim.fade_in, android.R.anim.fade_out)
        binding.apply {
            nextBt.setOnClickListener {
                purchasedPreference.putBoolean(IS_SHOW_ON_BOARDINGS,true)
                startActivity(Intent(this@OnBoardingThreeActivity,MainActivity::class.java),options.toBundle())
                finish()
            }
            skipText.setOnClickListener {
                purchasedPreference.putBoolean(IS_SHOW_ON_BOARDINGS,true)
                startActivity(Intent(this@OnBoardingThreeActivity,MainActivity::class.java),options.toBundle())
                finish()
            }
        }
    }
}