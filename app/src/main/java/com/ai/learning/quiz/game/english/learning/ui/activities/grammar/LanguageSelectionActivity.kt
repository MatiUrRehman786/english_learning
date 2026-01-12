package com.ai.learning.quiz.game.english.learning.ui.activities.grammar

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityLanguageSelectionBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.model_classes.LanguageModel
import com.ai.learning.quiz.game.english.learning.ui.adapters.SelectSourceLanguageAdapter
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.SELECTED_LANG_LOCALE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.SELECTED_LANG_SUPPORTED_CODE
import com.ai.learning.quiz.game.english.learning.utils.lists.AllLanguagesListData
import com.ai.learning.quiz.game.english.learning.utils.AppDataStore
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LanguageSelectionActivity : AppCompatActivity() {

    private val binding : ActivityLanguageSelectionBinding by lazy {ActivityLanguageSelectionBinding.inflate(layoutInflater)}

    @Inject
    lateinit var appDataStore: AppDataStore

    private var selectSourceLanguageAdapter : SelectSourceLanguageAdapter ? = null

    private var languageType = "target"

    private var languageModel : LanguageModel ?= null

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        getSelectedToTranslationLanguage()
        setUpClickListener()

    }

    private fun init(){

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }

        AppEvents.LANGUAGE_SELECTION_ACTIVITY.postFirebaseEvent()

        selectSourceLanguageAdapter =  SelectSourceLanguageAdapter(
            AllLanguagesListData.sourceLanguageList,appDataStore,languageType){ langModel ->
            languageModel = langModel

        }
        binding.apply {
            languagesRv.adapter = selectSourceLanguageAdapter
        }
    }

    private fun setUpClickListener(){

        binding.apply {
            selectLanguageButton.setOnClickListener {
                languageModel?.let { it1 -> saveSelectedLanguage(it1) }
                navigateToActivity(CategoriesActivity::class.java)
                finish()
            }
            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }

    }

    private fun saveSelectedLanguage(languageModel: LanguageModel) {

        lifecycleScope.launch(Dispatchers.IO) {
            if (languageType == "source") {
                appDataStore.saveFromLanguageModelToDataStore(languageModel)
                SELECTED_LANG_LOCALE = languageModel.languageCode
            } else if (languageType == "target") {
                appDataStore.saveToLanguageModelToDataStore(languageModel)
                SELECTED_LANG_LOCALE = languageModel.languageCode
            }
        }

    }

    private fun getSelectedToTranslationLanguage(){

        lifecycleScope.launch {
            appDataStore.getToLanguageModelFromDataStore.collect{ langModel ->
                languageModel = langModel
                SELECTED_LANG_LOCALE = languageModel?.languageCode.toString()
                SELECTED_LANG_SUPPORTED_CODE = languageModel?.supportedCode.toString()
            }
        }

    }

}