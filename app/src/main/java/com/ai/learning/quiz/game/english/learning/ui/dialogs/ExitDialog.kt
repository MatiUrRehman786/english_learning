package com.ai.learning.quiz.game.english.learning.ui.dialogs

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.fragment.app.DialogFragment
import com.ai.learning.quiz.game.english.learning.databinding.DialogExitBinding
import com.ai.learning.quiz.game.english.learning.extensions.setWidthPercent

class ExitDialog : DialogFragment() {

    private var binding : DialogExitBinding?= null

    private var callBack: (() -> Unit)? = null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        dialog?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        binding = DialogExitBinding.inflate(layoutInflater,container,false)
        return binding?.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.apply {
            delete.setOnClickListener {
                callBack?.invoke()
                dismiss()
            }
            cancel.setOnClickListener {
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

    fun setCallback(callback: () -> Unit) {
        this.callBack = callback
    }

    companion object {

        fun newInstance(): ExitDialog {
            val dialog = ExitDialog()
            return dialog
        }
    }
}