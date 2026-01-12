package com.ai.learning.quiz.game.english.learning.ui.activities.grammar

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityCategoriesBinding
import com.ai.learning.quiz.game.english.learning.model_classes.CategoriesModel
import com.ai.learning.quiz.game.english.learning.ui.adapters.CategoriesAdapter
import com.ai.learning.quiz.game.english.learning.ui.bottom_sheets.GrammarTopicFragment
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import com.ai.learning.quiz.game.english.learning.utils.lists.CategoriesList
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CategoriesActivity : AppCompatActivity() {

    private val binding : ActivityCategoriesBinding by lazy { ActivityCategoriesBinding.inflate(layoutInflater) }

    private var categoriesList : ArrayList<CategoriesModel> ?= null

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(binding.root)
        init()

    }

    private fun init(){

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }
        AppEvents.GRAMMAR_CATEGORIES_ACTIVITY.postFirebaseEvent()

        categoriesList = CategoriesList.setCategoriesList(this@CategoriesActivity)

        binding.apply {
            categoriesRv.adapter = CategoriesAdapter(categoriesList!!){
                val bottomSheetDialog = GrammarTopicFragment.newInstance(it)
                bottomSheetDialog.show(supportFragmentManager, "grammar_fragment")
            }
            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }


}