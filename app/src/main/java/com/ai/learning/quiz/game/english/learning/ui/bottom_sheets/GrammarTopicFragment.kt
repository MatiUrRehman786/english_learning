package com.ai.learning.quiz.game.english.learning.ui.bottom_sheets

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.ai.learning.quiz.game.english.learning.R
import com.ai.learning.quiz.game.english.learning.databinding.FragmentGrammerTopicBinding
import com.ai.learning.quiz.game.english.learning.extensions.navigateToActivity
import com.ai.learning.quiz.game.english.learning.model_classes.CategoriesModel
import com.ai.learning.quiz.game.english.learning.ui.activities.grammar.GrammarQuizActivity
import com.ai.learning.quiz.game.english.learning.ui.activities.grammar.GrammarTranslationActivity
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.CATEGORY_MODEL
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_PHRASE
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_QUIZ
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.GRAMMAR_WORD
import com.ai.learning.quiz.game.english.learning.utils.events.AppEvents
import com.ai.learning.quiz.game.english.learning.utils.events.AppFireBaseEvent.postFirebaseEvent
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


class GrammarTopicFragment : BottomSheetDialogFragment() {

    private var binding : FragmentGrammerTopicBinding ?= null

    private var categoriesModel : CategoriesModel ?= null


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentGrammerTopicBinding.inflate(layoutInflater,container,false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        init()
        setUpClickListener()

    }

    private fun init(){
        categoriesModel = arguments?.getParcelable(CATEGORY_MODEL)
        binding?.apply {
            categoriesModel?.categoryImage?.let { categoryImage.setImageResource(it) }
            categoryName.text = categoriesModel?.categoryTitle
        }
    }

    private fun setUpClickListener(){

    binding?.apply {
        crossImage.setOnClickListener {
            dismiss()
        }
        startWordsBt.setOnClickListener {
            AppEvents.GRAMMAR_LEARNING_WORDS_ACTIVITY.postFirebaseEvent()
            val bundle = Bundle()
            bundle.putParcelable(CATEGORY_MODEL,categoriesModel)
            bundle.putBoolean(GRAMMAR_WORD,true)
            requireActivity().navigateToActivity(GrammarTranslationActivity::class.java,bundle)
            dismiss()
        }
        startPhraseBt.setOnClickListener {
            AppEvents.GRAMMAR_LEARNING_PHRASE_ACTIVITY.postFirebaseEvent()
            val bundle = Bundle()
            bundle.putParcelable(CATEGORY_MODEL,categoriesModel)
            bundle.putBoolean(GRAMMAR_PHRASE, true)
            requireActivity().navigateToActivity(GrammarTranslationActivity::class.java,bundle)
            dismiss()
        }
        startQuizBt.setOnClickListener {
            AppEvents.GRAMMAR_LEARNING_QUIZ_ACTIVITY.postFirebaseEvent()
            val bundle = Bundle()
            bundle.putParcelable(CATEGORY_MODEL,categoriesModel)
            bundle.putBoolean(GRAMMAR_QUIZ, true)
            requireActivity().navigateToActivity(GrammarQuizActivity::class.java,bundle)
            dismiss()
        }
    }

    }

    override fun getTheme(): Int {
        return R.style.TransparentBottomSheetDialogTheme

    }

    companion object {
        fun newInstance(data: CategoriesModel): GrammarTopicFragment {
            val fragment = GrammarTopicFragment()
            val bundle = Bundle().apply {
                putParcelable(CATEGORY_MODEL, data)
            }
            fragment.arguments = bundle
            return fragment
        }
    }


}