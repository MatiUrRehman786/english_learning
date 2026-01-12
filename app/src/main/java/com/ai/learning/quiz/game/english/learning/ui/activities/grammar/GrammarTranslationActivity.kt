package com.ai.learning.quiz.game.english.learning.ui.activities.grammar

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityGrammarTranslationBinding
import com.ai.learning.quiz.game.english.learning.model_classes.CategoriesModel
import com.ai.learning.quiz.game.english.learning.ui.adapters.GrammarDataTranslationAdapter
import com.ai.learning.quiz.game.english.learning.ui.view_models.AiLearningTranslationViewModel
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.CATEGORY_MODEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_PHRASE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_QUIZ
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_WORD
import com.ai.learning.quiz.game.english.learning.utils.AppDataStore
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.TextToSpeechHelper
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.commonPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.commonWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.greetingsPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.greetingsWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.locationPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.locationWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.makingFriendsPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.makingFriendsWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.numberAndMoneyPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.numberAndMoneyWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.phoneInternetMailPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.phoneInternetMailWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.shoppingPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.shoppingWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.timeAndDatePhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.timeAndDateWords
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.travelPhrases
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarSectionListData.travelWords
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class GrammarTranslationActivity : AppCompatActivity() {

    private val binding : ActivityGrammarTranslationBinding by  lazy { ActivityGrammarTranslationBinding.inflate(layoutInflater) }

    private val aiLearningTranslationViewModel : AiLearningTranslationViewModel by viewModels()

    @Inject
    lateinit var appDataStore: AppDataStore

    @Inject
    lateinit var textToSpeech: TextToSpeech

    @Inject
    lateinit var textToSpeechHelper: TextToSpeechHelper

    private var grammarDataTranslationAdapter : GrammarDataTranslationAdapter ?= null

    private var categoriesModel : CategoriesModel ?= null

    private var tempLanguage = ""

    private var isGrammarWord = false

    private var isGrammarPhrase = false

    private var isGrammarQuiz = false

    private var translatedLanguageName = ""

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
        categoriesModel = intent.extras?.getParcelable(CATEGORY_MODEL)
        isGrammarWord = intent.extras?.getBoolean(GRAMMAR_WORD) == true
        isGrammarPhrase = intent.extras?.getBoolean(GRAMMAR_PHRASE) == true
        isGrammarQuiz = intent.extras?.getBoolean(GRAMMAR_QUIZ) == true
        Log.e("DEV TAG", "init: isGrammarWord => $isGrammarWord , isGrammarPhrase => $isGrammarPhrase , isGrammarQuiz => " +
                "$isGrammarQuiz")

        if (isGrammarWord){
            when(categoriesModel?.categoryTitle){
                getString(R.string.number_and_money) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(numberAndMoneyWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.travel_directions) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(travelWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.greetings) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(greetingsWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.common_expressions) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(commonWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.location) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(locationWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.phone_internet_mail) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(phoneInternetMailWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.time_and_dates) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(timeAndDateWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.making_friends) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(makingFriendsWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.shopping) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(shoppingWords,aiLearningTranslationViewModel,textToSpeechHelper)
                }
            }

        }
        else if (isGrammarPhrase){
            when(categoriesModel?.categoryTitle){
                getString(R.string.number_and_money) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(numberAndMoneyPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.travel_directions) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(travelPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.greetings) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(greetingsPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.common_expressions) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(commonPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.location) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(locationPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.phone_internet_mail) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(phoneInternetMailPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.time_and_dates) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(timeAndDatePhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.making_friends) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(makingFriendsPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
                getString(R.string.shopping) -> {
                    grammarDataTranslationAdapter = GrammarDataTranslationAdapter(shoppingPhrases,aiLearningTranslationViewModel,textToSpeechHelper)
                }
            }

        }
        else{
            println("")
        }
        binding.grammarTextRv.adapter = grammarDataTranslationAdapter
    }

    private fun setUpClickListener(){
        binding.apply {
            swapLang.setOnClickListener {

                tempLanguage = fromLangText.text.toString()
                fromLangText.text = toLangText.text.toString()
                toLangText.text = tempLanguage
                grammarDataTranslationAdapter?.swapAllTexts()
            }
            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }
    private fun getSelectedToTranslationLanguage(){
        lifecycleScope.launch {
            appDataStore.getToLanguageModelFromDataStore.collect{ langModel ->
                translatedLanguageName = langModel.languageName
                binding.toLangText.text = translatedLanguageName

                intTextToSpeech(langModel.languageCode,langModel.countryCode)

            }
        }
    }
    private fun intTextToSpeech(languageCode: String,countryCode: String){
        textToSpeechHelper.initialize(TextToSpeech.OnInitListener { status ->
            if (status == TextToSpeech.SUCCESS) {
                val result = textToSpeechHelper.setLanguage(Locale(languageCode, countryCode))
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    print("TextToSpeech LANG_MISSING_DATA")
                } else {
                    print("TextToSpeech initialized successfully")
                }
            } else {
                print("TextToSpeech initialization failed")
            }
        })

    }
    override fun onDestroy() {
        super.onDestroy()
        textToSpeech.stop()
        textToSpeech.shutdown()
    }
}