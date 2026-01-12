package com.ai.learning.quiz.game.english.learning.ui.activities.quiz

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.InterstitialAdsAiLearning
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityQuizBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.extensions.showToast
import com.ai.learning.quiz.game.english.learning.model_classes.QuizDataModel
import com.ai.learning.quiz.game.english.learning.ui.activities.game.GameResultActivity
import com.ai.learning.quiz.game.english.learning.ui.adapters.GrammarQuizOptionAdapter
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GAME_SCORE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.LEVEL_NUMBER
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.QUIZ_SCORE
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import com.ai.learning.quiz.game.english.learning.utils.lists.GrammarQuizLists.numberQuizList
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level01
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level02
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level03
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level04
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level05
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level06
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level07
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level08
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level09
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level10
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level11
import com.ai.learning.quiz.game.english.learning.utils.lists.QuizDataList.quizDataList_Level12
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class QuizActivity : AppCompatActivity() {

    private val binding : ActivityQuizBinding by lazy { ActivityQuizBinding.inflate(layoutInflater) }

    private var adapter: GrammarQuizOptionAdapter? = null

    private var currentQuestionIndex = 0

    private var selectedAnswer: String? = null

    private var questionList: QuizDataModel?= null

    private var levelNumber = ""

    private var quizScore = 0

    @Inject
    lateinit var purchasedPreference : PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)

        init()
        loadQuestion()
        setupClickListener()
    }

    private fun init(){

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }
        levelNumber = intent.extras?.getString(LEVEL_NUMBER).toString()
        Log.d("DEV TAG", "init: levelNumber $levelNumber ")
    }

    private fun setupClickListener(){
        binding.continueButton.setOnClickListener {
            if (selectedAnswer == null) {
                showToast("Please select an option")
                return@setOnClickListener
            }

            if (selectedAnswer == questionList!!.correctAnswer) {
                quizScore++
                Log.d("DEV TAG", "init: quizScore $quizScore ")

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
                if (quizScore > 3){
//                    InterstitialAdsAiLearning.showAndLoadInterstitialAdsAiLearning(this@QuizActivity,
//                        getString(R.string.interstitial_ad_id)) {
                        val bundle = Bundle()
                        bundle.putString(LEVEL_NUMBER,levelNumber)
                        bundle.putBoolean(IS_FOR_QUIZ_LEVEL,true)
                        navigateToActivity(LevelCompletionActivity::class.java,bundle)
                        finish()
  //                  }

                }else{

                    finish()
//                    InterstitialAdsAiLearning.showAndLoadInterstitialAdsAiLearning(this@QuizActivity,
//                        getString(R.string.interstitial_ad_id)) {
                        val bundle = Bundle()
                        bundle.putString(LEVEL_NUMBER,levelNumber)
                        bundle.putBoolean(IS_FOR_QUIZ_LEVEL,true)
                        bundle.putInt(QUIZ_SCORE, quizScore)
                        navigateToActivity(QuizFailureActivity::class.java,bundle)
 //                   }

                }

            }
        }
        binding.back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun loadQuestion() {

        when(levelNumber){
            "Level 01" ->{
                questionList = quizDataList_Level01[currentQuestionIndex]
            }
            "Level 02" ->{
                questionList = quizDataList_Level02[currentQuestionIndex]

            }
            "Level 03" ->{
                questionList = quizDataList_Level03[currentQuestionIndex]
            }
            "Level 04" ->{
                questionList = quizDataList_Level04[currentQuestionIndex]
            }
            "Level 05" ->{
                questionList = quizDataList_Level05[currentQuestionIndex]
            }
            "Level 06" ->{
                questionList = quizDataList_Level06[currentQuestionIndex]
            }
            "Level 07" ->{
                questionList = quizDataList_Level07[currentQuestionIndex]
            }
            "Level 08" ->{
                questionList = quizDataList_Level08[currentQuestionIndex]
            }
            "Level 09" ->{
                questionList = quizDataList_Level09[currentQuestionIndex]
            }
            "Level 10" ->{
                questionList = quizDataList_Level10[currentQuestionIndex]
            }
            "Level 11" ->{
                questionList = quizDataList_Level11[currentQuestionIndex]
            }
            "Level 12" ->{
                questionList = quizDataList_Level12[currentQuestionIndex]
            }
        }

        binding.questionStatement.text = questionList?.questionStatement

        binding.questionText.text = questionList?.questionText

        questionList?.questionStatement?.let { binding.questionStatement.text}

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