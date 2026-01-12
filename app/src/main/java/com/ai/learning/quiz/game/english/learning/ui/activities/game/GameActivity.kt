package com.ai.learning.quiz.game.english.learning.ui.activities.game

import android.os.Bundle
import android.os.CountDownTimer
import androidx.appcompat.app.AppCompatActivity
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.InterstitialAdsAiLearning
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.databinding.ActivityGameBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.extensions.showToast
import com.ai.learning.quiz.game.english.learning.model_classes.GameQuestionModel
import com.ai.learning.quiz.game.english.learning.ui.activities.DrawerActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.quiz.LevelCompletionActivity
import com.ai.learning.quiz.game.english.learning.ui.dialogs.ExitDialog
import com.ai.learning.quiz.game.english.learning.ui.dialogs.GameResultDialog
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GAME_SCORE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.IS_FOR_QUIZ_LEVEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.LEVEL_NUMBER
import com.ai.learning.quiz.game.english.learning.utils.UtilsMethods.showShortToast
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import com.ai.learning.quiz.game.english.learning.utils.lists.GameQuestionList

class GameActivity : AppCompatActivity() {

    private val binding: ActivityGameBinding by lazy { ActivityGameBinding.inflate(layoutInflater) }

    private var questionList: List<GameQuestionModel> = emptyList()

    private var currentQuestionIndex = 0

    private var isAnswerClicked = false

    private lateinit var timer: CountDownTimer

    private var levelNumber = ""

    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        binding.back.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

    }

    private fun init() {

        AppEvents.GAME_PLAYING_ACTIVITY.postFirebaseEvent()

//        SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
//            resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        levelNumber = intent.extras?.getString(LEVEL_NUMBER).orEmpty()
        questionList = when (levelNumber) {
            "Level 01" -> GameQuestionList.gameDataList_Level01
            "Level 02" -> GameQuestionList.gameDataList_Level02
            "Level 03" -> GameQuestionList.gameDataList_Level03
            "Level 04" -> GameQuestionList.gameDataList_Level04
            else -> GameQuestionList.gameDataList_Level01
        }
        if (questionList.isNotEmpty()) {
            loadQuestion()
        } else {
           showToast("No questions available for this level.")
            finish()
        }

    }

    private fun loadQuestion() {

        val currentQuestion = questionList[currentQuestionIndex]
        binding.questionText.text = currentQuestion.questionText
        binding.optionText01.text = currentQuestion.option_01
        binding.optionText02.text = currentQuestion.option_02
        isAnswerClicked = false
        restartTimer()
        startAnimation()
        binding.lemon1Cll.setOnClickListener {
            validateAnswer(currentQuestion.option_01, currentQuestion.correctAnswer)
        }
        binding.lemon2Cll.setOnClickListener {
            validateAnswer(currentQuestion.option_02, currentQuestion.correctAnswer)
        }

    }

    private fun restartTimer() {

        if (::timer.isInitialized) {
            timer.cancel()
        }
        timer = object : CountDownTimer(5000, 1000) {
            override fun onTick(millisUntilFinished: Long) {

            }
            override fun onFinish() {
                if (!isAnswerClicked) {
//                    showShortToast(this@GameActivity, "Time's up! Moving to next question.")
//                    moveToNextQuestion()
                    binding.lottiView.pauseAnimation()
                    val dialog = GameResultDialog.newInstance("Time's up! Moving to next question.")
                    dialog.setCallback { isConfirmed ->
                        if (isConfirmed) {
                            moveToNextQuestion()

                        } else {
                            finish()
                        }
                    }
                    dialog.show(supportFragmentManager, "GameResultDialog")
                }
            }
        }.start()

    }

    private fun startAnimation() {

        binding.lottiView.apply {
            setAnimation(R.raw.juice_animation)
            playAnimation()
        }

    }

    private fun validateAnswer(selectedOption: String, correctAnswer: String) {

        if (isAnswerClicked) return
        isAnswerClicked = true
        timer.cancel()
        if (selectedOption == correctAnswer) {
            binding.lottiView.pauseAnimation()
            val dialog = GameResultDialog.newInstance("Correct Answer!")
            dialog.setCallback { isConfirmed ->
                if (isConfirmed) {
                    moveToNextQuestion()

                } else {
                    finish()
                }
            }
            dialog.show(supportFragmentManager, "GameResultDialog")

//            showShortToast(this, "Correct Answer!")
            score += 1
        } else {
            binding.lottiView.pauseAnimation()
//            showShortToast(this, "Wrong Answer!")
            val dialog = GameResultDialog.newInstance("Wrong Answer!")
            dialog.setCallback { isConfirmed ->
                if (isConfirmed) {
                    moveToNextQuestion()

                } else {
                    finish()
                }
            }
            dialog.show(supportFragmentManager, "GameResultDialog")
        }

    }

    private fun moveToNextQuestion() {

        currentQuestionIndex++
        if (currentQuestionIndex < questionList.size) {
            loadQuestion()
        } else {
         /*   val bundle = Bundle()
            bundle.putString(LEVEL_NUMBER,levelNumber)
            bundle.putBoolean(IS_FOR_QUIZ_LEVEL,false)
            navigateToActivity(LevelCompletionActivity::class.java,bundle)
            finish() */
//            InterstitialAdsAiLearning.showAndLoadInterstitialAdsAiLearning(this@GameActivity,
//                getString(R.string.interstitial_ad_id)) {
                val bundle = Bundle()
                bundle.putString(LEVEL_NUMBER,levelNumber)
                bundle.putBoolean(IS_FOR_QUIZ_LEVEL,false)
                bundle.putInt(GAME_SCORE,score)
                navigateToActivity(GameResultActivity::class.java,bundle)
                finish()
    //        }
        }

    }

    override fun onDestroy() {
        super.onDestroy()

        if (::timer.isInitialized) {
            timer.cancel()
        }

    }
}
