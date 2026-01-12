package com.ai.learning.quiz.game.english.learning.ui.dialogs

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import androidx.core.content.ContextCompat
import androidx.fragment.app.DialogFragment
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.DialogRateUsBinding
import com.ai.learning.quiz.game.english.learning.extensions.setWidthPercent
import com.ai.learning.quiz.game.english.learning.utils.UtilsMethods.rateUsNow

class RateUsDialog : DialogFragment()  {

    private var binding : DialogRateUsBinding?= null

    private var star:Int=0


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        dialog?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        binding = DialogRateUsBinding.inflate(layoutInflater,container,false)
        return binding?.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.apply {


            star1.setOnClickListener {
                star1.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.star_selected))
                star2.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.star_unselected))
                star3.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star4.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star5.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star =1
                Log.d("rateValue", "rateValue: $star")
            }
            star2.setOnClickListener {
                star1.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.star_selected))
                star2.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star3.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star4.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star5.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star =2
                Log.d("rateValue", "rateValue: $star")
            }
            star3.setOnClickListener {
                star1.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star2.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star3.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star4.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star5.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star =3
                Log.d("rateValue", "rateValue: $star")
            }
            star4.setOnClickListener {
                star1.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star2.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star3.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star4.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star5.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_unselected))
                star =4
                Log.d("rateValue", "rateValue: $star")
            }
            star5.setOnClickListener {
                star1.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star2.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star3.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star4.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star5.setImageDrawable(ContextCompat.getDrawable(requireContext(),R.drawable.star_selected))
                star =5
                Log.d("rateValue", "rateValue: $star")
            }
            submit.setOnClickListener {
                rateUsNow(requireContext(),star,this@RateUsDialog)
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


    companion object {

        fun newInstance(): RateUsDialog {
            val dialog = RateUsDialog()
            return dialog
        }
    }
}