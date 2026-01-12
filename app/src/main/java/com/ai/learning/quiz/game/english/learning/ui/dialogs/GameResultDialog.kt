package com.ai.learning.quiz.game.english.learning.ui.dialogs

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.ai.learning.quiz.game.english.learning.databinding.DialogGameResultBinding
import com.ai.learning.quiz.game.english.learning.extensions.setWidthPercent
class GameResultDialog : DialogFragment() {

    private var binding: DialogGameResultBinding? = null
    private var callBack: ((Boolean) -> Unit)? = null

    private var message: String? = null  // <-- Add this variable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        message = arguments?.getString("message") // <-- Retrieve argument
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        dialog?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        binding = DialogGameResultBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.apply {
            exitText2.text = message
            move.setOnClickListener {
                callBack?.invoke(true)
                dismiss()
            }
            home.setOnClickListener {
                callBack?.invoke(false)
                dismiss()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        dialog?.let {
            it.setWidthPercent()
            it.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        }
    }

    fun setCallback(callback: (Boolean) -> Unit) {
        this.callBack = callback
    }

    companion object {
        fun newInstance(message: String): GameResultDialog {
            val dialog = GameResultDialog()
            dialog.isCancelable=false
            val args = Bundle()
            args.putString("message", message)
            dialog.arguments = args
            return dialog
        }
    }
}
