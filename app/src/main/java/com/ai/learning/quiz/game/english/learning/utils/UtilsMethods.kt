package com.ai.learning.quiz.game.english.learning.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.ai.learning.quiz.game.english.learning.BuildConfig

object UtilsMethods {

     fun showShortToast(context : Context, message: String) {

        val toast = Toast.makeText(context, message, Toast.LENGTH_SHORT)
        toast.show()
        Handler(Looper.getMainLooper()).postDelayed({
            toast.cancel()
        }, 1000)

    }

    fun rateUsNow(context : Context,star : Int,dialog: DialogFragment) {
        try {

            if (star > 3) {

                val uri: Uri = Uri.parse("market://details?id=${BuildConfig.APPLICATION_ID}")

                val goToMarket = Intent(Intent.ACTION_VIEW, uri)

                goToMarket.addFlags(
                    Intent.FLAG_ACTIVITY_NO_HISTORY or Intent.FLAG_ACTIVITY_NEW_DOCUMENT or Intent.FLAG_ACTIVITY_MULTIPLE_TASK
                )
                try {

                    context.startActivity(goToMarket)
                    dialog.dismiss()

                } catch (e: ActivityNotFoundException) {

                    context.startActivity(
                        Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("http://play.google.com/store/apps/details?id=${BuildConfig.APPLICATION_ID}")
                        )
                    )
                    dialog.dismiss()

                }

            } else {

                Log.d("rateValue", "Thanks for the feedback ")
                Toast.makeText(context,"Thanks for the feedback", Toast.LENGTH_SHORT).show()
                dialog.dismiss()

            }
        }catch (_:Exception){

        }
    }

    fun hideKeyboard(view: View) {
        val imm = view.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }
}