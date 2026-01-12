package com.ai.learning.quiz.game.english.learning.ui.activities.ai_bot

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.ads_implementation.SimpleBannerAd
import com.ai.learning.quiz.game.english.learning.app_billing.SubscriptionUtils
import com.ai.learning.quiz.game.english.learning.data.api_request.Message
import com.ai.learning.quiz.game.english.learning.databinding.ActivityAiBotChatBinding
import com.ai.learning.quiz.game.english.learning.domain.entities.ChatBotHistory
import com.ai.learning.quiz.game.english.learning.enums.NetworkApiState
import com.ai.learning.quiz.game.english.learning.extensions.gone
import com.ai.learning.quiz.game.english.learning.extensions.showToast
import com.ai.learning.quiz.game.english.learning.extensions.visible
import com.ai.learning.quiz.game.english.learning.ui.adapters.ChatBotHistoryAdapter
import com.ai.learning.quiz.game.english.learning.ui.view_models.ChatBotViewModel
import com.ai.learning.quiz.game.english.learning.ui.view_models.OpenAiViewModel
import com.ai.learning.quiz.game.english.learning.utils.AppConstants
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.CHAT_BOT_AUTH_TOKEN
import com.ai.learning.quiz.game.english.learning.utils.PurchasedPreference
import com.ai.learning.quiz.game.english.learning.utils.UtilsMethods.hideKeyboard
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import org.json.JSONObject
import javax.inject.Inject

@AndroidEntryPoint
class AiBotChatActivity : AppCompatActivity() {

    private val binding : ActivityAiBotChatBinding by lazy { ActivityAiBotChatBinding.inflate(layoutInflater) }

    private val openAiViewModel : OpenAiViewModel by viewModels()

    private val chatBotViewModel : ChatBotViewModel by viewModels()

    private var textToChat = ""

    private var isRvVisible = false

    @Inject
    lateinit var purchasedPreference: PurchasedPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        init()
        setupListeners()

    }

    private fun init(){

        if (purchasedPreference.getRemoteValuesForAds(AppConstants.BANNER_AD_CONTROLLER) ==  "1"){
            SimpleBannerAd.loadSimpleBannerAd(this,binding.adsBannerPlaceHolder,
                resources.getString(R.string.banner_ad_id),!SubscriptionUtils.isUserSubscribed(this))
        }else{
            Log.e("DEV TAG", "BANNER_AD_CONTROLLER is off")
        }

        chatBotViewModel.viewModelScope.launch {
            chatBotViewModel.getAllHistory.collect{
                if(it.isNotEmpty()){

                    if (!isRvVisible){
                        binding.initialGroup.gone()
                        binding.chatBotRv.visible()
                        binding.addChatLL.visible()
                        binding.chatBotRv.adapter = ChatBotHistoryAdapter(it)
                    }else{
                        binding.chatBotRv.gone()
                    }
                }else{
                    binding.initialGroup.visible()
                    binding.chatBotRv.gone()
                }
            }
        }

    }

    private fun setupListeners(){

        binding.apply {
            addChatLL.setOnClickListener {
                isRvVisible = true
                initialGroup.gone()
                chatBotRv.gone()
                contentGroup.visible()
            }

            sendButton.setOnClickListener {
                hideKeyboard(sendButton)
                textToChat = inputEt.text.toString()

                if (textToChat.isNotEmpty()){
                    inputResultText.text = textToChat
                    val messageList = ArrayList<Message>()
                    messageList.add(Message("user", textToChat))
                    chatCompletionResponse(messageList)
                }else{
                    showToast("Chat text field must not be empty")
                }
            }

            back.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }


    private fun chatCompletionResponse(messageList : ArrayList<Message>){
        lifecycleScope.launch {
            openAiViewModel.postRequestChatCompletion(CHAT_BOT_AUTH_TOKEN,messageList).collect { state ->

                when(state){
                    is NetworkApiState.Error -> {
                        Log.e("DEV TAG", "observeData: ${state.error}")
                        showToast("Could not find results for that query")
                        binding.animation.gone()
                    }

                    NetworkApiState.Loading -> {
                          binding.animation.visible()
                        Log.e("DEV TAG", "observeData: Loading}")

                    }
                    is NetworkApiState.Success -> {
                        binding.animation.gone()
                            if (state.data.choices.isNotEmpty()) {
                                val content = state.data.choices[0].message.content
                                Log.e("TAG", "observeChatResponse: Success $content")
                                binding.contentScroll.visible()
                                binding.outputResultText.text = content

                                chatBotViewModel.saveHistory(ChatBotHistory(0,textToChat,content,System.currentTimeMillis()))
                            }
                    }
                    else -> {}
                }
            }
        }

    }


}