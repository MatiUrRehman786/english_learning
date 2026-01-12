package com.ai.learning.quiz.game.english.learning.ui.activities.grammar

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityGrammarQuizBinding
import com.ai.learning.quiz.game.english.learning.extensions.showToast
import com.ai.learning.quiz.game.english.learning.model_classes.CategoriesModel
import com.ai.learning.quiz.game.english.learning.model_classes.GrammarQuizModel
import com.ai.learning.quiz.game.english.learning.ui.adapters.GrammarQuizOptionAdapter
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.CATEGORY_MODEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_PHRASE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_QUIZ
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_WORD
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.expressionQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.friendshipQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.greetingQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.locationQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.numberQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.phoneNumberQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.shoppingQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.timeQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.travelQuizList
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class GrammarQuizActivity : AppCompatActivity() {


    private val binding: ActivityGrammarQuizBinding by lazy { ActivityGrammarQuizBinding.inflate(layoutInflater) }

    private var adapter: GrammarQuizOptionAdapter? = null

    private var currentQuestionIndex = 0

    private var selectedAnswer: String? = null

    private var categoriesModel : CategoriesModel?= null

    private var isGrammarWord = false

    private var isGrammarPhrase = false

    private var isGrammarQuiz = false

    private var questionList: GrammarQuizModel ?= null

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        init()
        setupClickListener()
        loadQuestion()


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

    }

    private fun setupClickListener(){
        binding.continueButton.setOnClickListener {
            if (selectedAnswer == null) {
                showToast("Please select an option")
                return@setOnClickListener
            }

            if (currentQuestionIndex < numberQuizList.size - 1) {
                currentQuestionIndex++
                selectedAnswer = null
                binding.progressBar.progress += 22
                when (currentQuestionIndex) {
                    1 -> {
                        binding.text2.background = ContextCompat.getDrawable(this,R.drawable.polygon)
                    }
                    2 -> {
                        binding.text3.background = ContextCompat.getDrawable(this,R.drawable.polygon)

                    }
                    3 -> {
                        binding.text4.background = ContextCompat.getDrawable(this,R.drawable.polygon)
                    }
                }

                loadQuestion()
            } else {
                showToast("Quiz Completed!")
                finish()
            }
        }
        binding.back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

    }

    private fun loadQuestion() {
        if (isGrammarQuiz){
            when(categoriesModel?.categoryTitle){
                getString(R.string.number_and_money) -> {
                    questionList = numberQuizList[currentQuestionIndex]
                }
                getString(R.string.travel_directions) -> {
                    questionList = travelQuizList[currentQuestionIndex]
                }
                getString(R.string.greetings) -> {
                    questionList = greetingQuizList[currentQuestionIndex]
                }
                getString(R.string.common_expressions) -> {
                    questionList = expressionQuizList[currentQuestionIndex]
                }
                getString(R.string.location) -> {
                    questionList = locationQuizList[currentQuestionIndex]
                }
                getString(R.string.phone_internet_mail) -> {
                    questionList = phoneNumberQuizList[currentQuestionIndex]
                }
                getString(R.string.time_and_dates) -> {
                    questionList = timeQuizList[currentQuestionIndex]
                }
                getString(R.string.making_friends) -> {
                    questionList = friendshipQuizList[currentQuestionIndex]
                }
                getString(R.string.shopping) -> {
                    questionList = shoppingQuizList[currentQuestionIndex]
                }
            }

        }

        binding.questionText.text = questionList?.questionText

        questionList?.imageResId?.let { binding.hintImage.setImageResource(it) }

        if (adapter == null) {
            adapter = GrammarQuizOptionAdapter(questionList!!.options, questionList!!.correctAnswer) { selected ->
                selectedAnswer = selected
            }
            binding.optionRv.adapter = adapter
        } else {
            adapter?.updateOptions(questionList!!.options, questionList!!.correctAnswer)

        }
    }
}