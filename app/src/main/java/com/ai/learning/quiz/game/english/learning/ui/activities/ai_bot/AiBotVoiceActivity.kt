package com.ai.learning.quiz.game.english.learning.ui.activities.ai_bot

import android.Manifest
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.MotionEvent
import android.view.ViewConfiguration
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.databinding.ActivityAiBotVoiceBinding
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import com.ai.learning.quiz.game.english.learning.extensions.gone
import com.ai.learning.quiz.game.english.learning.extensions.invisible
import com.ai.learning.quiz.game.english.learning.extensions.showToast
import com.ai.learning.quiz.game.english.learning.extensions.visible
import com.ai.learning.quiz.game.english.learning.ui.view_models.OpenAiViewModel
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.CHAT_BOT_AUTH_TOKEN
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import okhttp3.ResponseBody
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import javax.inject.Inject

@AndroidEntryPoint
class AiBotVoiceActivity : AppCompatActivity() {

    private val binding : ActivityAiBotVoiceBinding by lazy { ActivityAiBotVoiceBinding.inflate(layoutInflater) }

    private val openAiViewModel : OpenAiViewModel by viewModels()

    private var audioFilePath: String? = null

    private var mediaPlayer: MediaPlayer? = null

    private var mediaRecorder: MediaRecorder? = null

    private var animatorSet: AnimatorSet? = null

    private var isAnimating = true

    private val RECORD_AUDIO_REQUEST_CODE = 100

    private var isRecording = false

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    private val handler = Handler(Looper.getMainLooper())

    private val runnable = Runnable {
        startRecording()
        isRecording = true
        Log.e("DEV TAG", "Started Recording")
    }

    private val microphonePermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                // Permission granted
                Toast.makeText(this, "Microphone permission granted", Toast.LENGTH_SHORT).show()
            } else {
                // Permission denied
                Toast.makeText(this, "Microphone permission denied", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        setUpListeners()
        checkMicrophonePermission()

    }

    private fun checkMicrophonePermission(): Boolean {
        return when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED -> {
                // Permission already granted
                true
            }
            shouldShowRequestPermissionRationale(Manifest.permission.RECORD_AUDIO) -> {
                // Show an explanation to the user why the permission is needed
                Toast.makeText(this, "Microphone permission is required for this feature", Toast.LENGTH_LONG).show()
                microphonePermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                false
            }
            else -> {
                // Request the permission
                microphonePermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                false
            }
        }
    }


    private fun init(){

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }
        binding.apply {
            animation.pauseAnimation()
        }

    }

    @SuppressLint("ClickableViewAccessibility")
    private  fun setUpListeners(){

        binding.apply {

            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }

            addVoiceChatLL.setOnClickListener {
                initialGroup.gone()
                recordingGroup.visible()
            }
            recordVoiceButtonImage.setOnClickListener {
                if (checkMicrophonePermission()){
                    recordVoiceButtonImage.invisible()
                    stopRecordVoiceButtonImage.visible()
                    startRecording()
                    isRecording = true
                    hintText.text = getString(R.string.tap_again_voice_button_to_stop_recording)
                }

            }
            stopRecordVoiceButtonImage.setOnClickListener {
                recordVoiceButtonImage.visible()
                stopRecordVoiceButtonImage.invisible()
                stopRecording()
                hintText.text = getString(R.string.tap_voice_button_and_start_speak)

            }

            /*
            recordVoiceButtonImage.setOnTouchListener { _, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        showToast( "Press long for recording")
                        if (checkRecordAudioPermission()) {
                             handler.postDelayed(
                                runnable,
                                ViewConfiguration.getLongPressTimeout().toLong()
                            )
                        } else {
                            requestRecordAudioPermission()
                        }
                        true
                    }

                    MotionEvent.ACTION_UP -> {
                        handler.removeCallbacks(runnable)

                        if (isRecording){
                            stopRecording()
                        }
                        true
                    }

                    else -> false
                }

            }
*/

        }

    }

    private fun startRecording() {

    //    showToast("Recording has been started")
        binding.animation.playAnimation()

        mediaPlayer?.let {
            if (it.isPlaying) {
                it.stop()
                it.release()
            }
        }

        animateImage()
        val outputDir = cacheDir
        val audioFile = File.createTempFile("audio_record", ".mp3", outputDir)
        audioFilePath = audioFile.absolutePath

        try {
            mediaRecorder = MediaRecorder().apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setOutputFile(audioFilePath)
                prepare()
                start()
            }
            isRecording = true
            println("Recording started!")
        } catch (e: Exception) {
            e.printStackTrace()
           // showToast("Error in media player")
            Log.e("DEV TAG", "Error starting MediaRecorder: ${e.message}")
            isRecording = false
        }
    }


    private fun stopRecording() {
        if (mediaRecorder != null && isRecording) {
            try {
                mediaRecorder?.apply {
                    stop()
                    release()
                }
                mediaRecorder = null
                isRecording = false
                println("Recording stopped! File saved at $audioFilePath")
            } catch (e: IllegalStateException) {
                e.printStackTrace()
              //  showToast("Error in media player")
                Log.e("DEV TAG", "Error stopping MediaRecorder: ${e.message}")
            }
        } else {
            Log.e("DEV TAG", "MediaRecorder is null")
        }
        stopAnimation()

        if (!audioFilePath.isNullOrEmpty()) {
            speechToTextApiResponse()
        } else {
            Log.e("DEV TAG", "Audio file path is empty")
        }
    }

    private fun speechToTextApiResponse() {
        lifecycleScope.launch {
            openAiViewModel.postSpeechToText(apiKey = CHAT_BOT_AUTH_TOKEN, filePath = audioFilePath.toString()).collect { state ->

                when (state) {

                    is NetworkApiState.Error -> {
                        Log.e("DEV TAG", "observeData: ${state.error}")
                        showToast("Some thing went wrong",)
                        audioFilePath = ""
                        binding.animation.pauseAnimation()
                    }

                    NetworkApiState.Loading -> {
                        Log.e("DEV TAG", "observeData: Loading}")
                       // binding.animation.playAnimation()
                    }

                    is NetworkApiState.Success -> {
                        audioFilePath = ""
                        Log.e("DEV TAG", "observeData: Success ${state.data.text}")
                        val messageList = ArrayList<Message>()
                        messageList.add(Message("user", state.data.text))
                        chatCompletionResponse(messageList)
                        binding.animation.pauseAnimation()

                    }
                    else -> {}
                }

            }

        }
    }
    private fun chatCompletionResponse(messageList : ArrayList<Message>){
        lifecycleScope.launch {
            openAiViewModel.postRequestChatCompletion(CHAT_BOT_AUTH_TOKEN,messageList).collect { state ->

                when(state){
                    is NetworkApiState.Error -> {
                        Log.e("DEV TAG", "observeData: ${state.error}")
                        showToast("Some thing went wrong")
                        audioFilePath = ""
                        binding.animation.pauseAnimation()

                    }

                    NetworkApiState.Loading -> {
                        Log.e("DEV TAG", "observeData: Loading}")
                    }
                    is NetworkApiState.Success -> {
                        if (state.data.choices.isNotEmpty()) {
                            val content = state.data.choices[0].message.content
                            Log.e("DEV TAG", "observeChatResponse: Success $content")
                            generateFinalVoice(content)
                        }
                        }
                    else -> {}
                }
            }
        }

    }
    private fun generateFinalVoice(content : String){
        lifecycleScope.launch {
            openAiViewModel.generateSpeechToFile(CHAT_BOT_AUTH_TOKEN,content).collect{ state ->
                when (state) {
                    is NetworkApiState.Error -> {
                        Log.e("DEV TAG", "observeFinalSpeech: ${state.error}")
                       showToast("Some thing went wrong")
                        binding.animation.pauseAnimation()

                    }

                    NetworkApiState.Loading -> {
                        Log.e("DEV TAG", "observeFinalSpeech: Loading}")

                    }
                    is NetworkApiState.Success -> {
                        Log.e("DEV TAG", "observeFinalSpeech: Success ${state.data}}")
                        val cachedFile = saveResponseToCache(state.data)
                        if (cachedFile != null) {
                            playAudioFromCache(cachedFile)
                          //  showToast("Cache file not null")
                        } else {
                            showToast("Error in playing audio")

                        }

                    }
                    else -> {
                    }
                }
            }

        }

    }

    private fun saveResponseToCache(responseBody: ResponseBody): File? {
        return try {
            val cacheFile = File(application.cacheDir, "speech.mp3")
            val inputStream: InputStream = responseBody.byteStream()
            val outputStream = FileOutputStream(cacheFile)

            inputStream.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }

            cacheFile
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun playAudioFromCache(file: File) {
        binding.animation.pauseAnimation()

        mediaPlayer?.release()

        mediaPlayer = MediaPlayer().apply {
            setDataSource(file.absolutePath)
            prepare()
            start()
        }

        mediaPlayer?.setOnCompletionListener {
            it.release()
            mediaPlayer = null
            file.delete()
        }
    }

    private fun animateImage() {

        isAnimating = true
        val scaleXIn = ObjectAnimator.ofFloat(binding.stopRecordVoiceButtonImage, "scaleX", 1f, 1.5f)
        val scaleYIn = ObjectAnimator.ofFloat(binding.stopRecordVoiceButtonImage, "scaleY", 1f, 1.5f)
        scaleXIn.duration = 500
        scaleYIn.duration = 500
        val scaleXOut = ObjectAnimator.ofFloat(binding.stopRecordVoiceButtonImage, "scaleX", 1.5f, 1f)
        val scaleYOut = ObjectAnimator.ofFloat(binding.stopRecordVoiceButtonImage, "scaleY", 1.5f, 1f)
        scaleXOut.duration = 500
        scaleYOut.duration = 500
        animatorSet = AnimatorSet().apply {
            play(scaleXIn).with(scaleYIn)
            play(scaleXOut).with(scaleYOut).after(scaleYIn)
            startDelay = 50
            addListener(object : android.animation.AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: android.animation.Animator) {
                    if (isAnimating) {
                        start()
                    }
                }
            })
            start()
        }
    }

    private fun stopAnimation() {
        isAnimating = false
        animatorSet?.removeAllListeners()
        animatorSet?.cancel()
        animatorSet = null
    }


    private fun checkRecordAudioPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestRecordAudioPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.RECORD_AUDIO),
            RECORD_AUDIO_REQUEST_CODE
        )
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
    }
}