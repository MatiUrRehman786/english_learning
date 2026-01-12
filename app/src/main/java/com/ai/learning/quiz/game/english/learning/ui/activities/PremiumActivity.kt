package com.ai.learning.quiz.game.english.learning.ui.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.app_billing.BillingHelperAiLearning
import com.ai.learning.quiz.game.english.learning.databinding.ActivityPremiumBinding

class PremiumActivity : AppCompatActivity() {

    private val binding : ActivityPremiumBinding by lazy { ActivityPremiumBinding.inflate(layoutInflater) }

    private var billingHelper: BillingHelperAiLearning? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(binding.root)
        billingHelper = BillingHelperAiLearning(this)

        binding.purchaseBt.setOnClickListener {
            billingHelper?.purchaseInAppAdsPackageFromConsole()
        }

        setupOptions()

    }

    private fun setupOptions() {

        val list = listOf(
            binding.option1Layout to binding.radioBtn,
            binding.option2Layout to binding.radioBtn2,
            binding.option3Layout to binding.radioBtn3
        )

        list.forEach { (layout, radio) ->

            // whole layout clickable
            layout.setOnClickListener {
                radio.isChecked = true
            }

            // when radio checked -> change background
            radio.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    layout.setBackgroundResource(R.drawable.bg_option_selected)

                    // unselect others
                    list.filter { it.second != radio }.forEach { (otherLayout, otherRadio) ->
                        otherRadio.isChecked = false
                        otherLayout.setBackgroundResource(R.drawable.bg_option_unselected)
                    }
                }
            }
        }
    }

}