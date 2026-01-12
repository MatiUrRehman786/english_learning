package com.ai.learning.quiz.game.english.learning.data.repository
import com.ai.learning.quiz.game.english.learning.generic_classes.DataTranslationState
import com.ai.learning.quiz.game.english.learning.utils.AppConstants.FORMAT_CS
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import javax.inject.Inject

class AiLearningTranslationRepository @Inject constructor() {


   suspend fun getAiTranslatedText(text: String, toLanguage: String, fromLanguage: String): Flow<DataTranslationState<String>> {
        return flow {

            try {
                val inputTextValue = URLEncoder.encode(text, "UTF-8")
                val inputToLangValue = URLEncoder.encode(toLanguage, "UTF-8")
                val inputFromLangValue = URLEncoder.encode(fromLanguage, "UTF-8")
                val data = getAiTranslationFromAPI(inputTextValue, inputToLangValue, inputFromLangValue)
                val translation = parseAiTranslationData(data)
                if (translation.isNotEmpty()) {
                    emit(DataTranslationState.Success(translation))
                } else {
                    emit(DataTranslationState.Error("No translation found"))
                }
            } catch (e: Exception) {
                emit(DataTranslationState.Error(e.localizedMessage ?: "Unknown error"))
            }

        }.flowOn(Dispatchers.IO)
    }


    private fun getAiTranslationFromAPI(text: String, toLang: String, fromLang: String): String {
        val url = "https://translate.google.com/translate_a/single?&client=gtx&sl=$fromLang&tl=$toLang&q=$text&dt=t"
        return getAiTranslationJunctionTextHTTP(url)
    }

    private fun parseAiTranslationData(dataValue: String): String {
        val jsonArray = JSONArray(dataValue).getJSONArray(0)
        val stringBuilder = StringBuilder()
        for (i in 0 until jsonArray.length()) {
            val translatedText = jsonArray.getJSONArray(i).getString(0)
            if (!translatedText.isNullOrEmpty() && translatedText != "null") {
                stringBuilder.append(translatedText)
            }
        }
        return stringBuilder.toString()
    }

    private fun getAiTranslationJunctionTextHTTP(linkUrl: String): String {
        val resultBuilder = StringBuilder()
        var junction: HttpURLConnection? = null

        try {
            junction = URL(linkUrl).openConnection() as HttpURLConnection
            junction.setRequestProperty("Accept-Charset", FORMAT_CS)
            junction.addRequestProperty("User-Agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1; SV1; .NET CLR 1.1.4322; .NET CLR 2.0.50727; .NET CLR 3.0.04506.30)")

            val `in` = BufferedReader(InputStreamReader(junction.inputStream, FORMAT_CS))
            var inputString: String?

            while (`in`.readLine().also { inputString = it } != null) {
                resultBuilder.append(inputString)
            }

            `in`.close()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            junction?.disconnect()
        }

        return resultBuilder.toString()
    }
}
