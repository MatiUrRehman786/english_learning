package com.ai.learning.quiz.game.english.learning.ui.activities.start_up_activities

import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.ActivityOnBoardingOneBinding
import com.ai.learning.quiz.game.english.learning.databinding.ActivityOnBoardingTwoBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.MainActivity

class OnBoardingTwoActivity : AppCompatActivity() {

    private val binding : ActivityOnBoardingTwoBinding by lazy { ActivityOnBoardingTwoBinding.inflate(layoutInflater) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setUpClickListener()

    }

    private fun setUpClickListener(){
        binding.apply {
            val options = ActivityOptions.makeCustomAnimation(this@OnBoardingTwoActivity,
                android.R.anim.fade_in, android.R.anim.fade_out)
            nextBt.setOnClickListener {
                startActivity(Intent(this@OnBoardingTwoActivity,OnBoardingThreeActivity::class.java),options.toBundle())
                finish()
            }
            skipText.setOnClickListener {
                startActivity(Intent(this@OnBoardingTwoActivity,OnBoardingThreeActivity::class.java),options.toBundle())
                finish()
            }
        }
    }
}