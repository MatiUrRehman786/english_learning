package com.ai.learning.quiz.game.english.learning.ads_implementation.consent_work

interface AiLearningAppConsentResponse {
    fun onConsentResponse(errorMessage: String? = null)
    fun onConsentPolicyRequired(isRequired: Boolean)
}