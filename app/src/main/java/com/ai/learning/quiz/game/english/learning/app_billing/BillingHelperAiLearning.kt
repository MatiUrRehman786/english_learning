package com.ai.learning.quiz.game.english.learning.app_billing

import android.app.Activity
import android.content.Context
import android.util.Log
import android.widget.Toast
import com.android.billingclient.api.*


class BillingHelperAiLearning(private val activityContext: Context) :
    PurchasesUpdatedListener {
    private var googleBillingClientAiLearning: BillingClient? = null
    private val TAG = "DEV TAG"
    private val listAvailableVideoDownloaderVidmarkPurchases = ArrayList<SkuDetails>()

    init {
        initBillingCallConnection()
    }

    private fun initBillingCallConnection() {
//        billingPreferencesVideoDownloaderVidmark =
//            activityContext.getSharedPreferences("PurchasePrefs", Context.MODE_PRIVATE)
        googleBillingClientAiLearning = BillingClient
            .newBuilder(activityContext)
            .enablePendingPurchases()
            .setListener(this)
            .build()
        googleBillingClientAiLearning?.startConnection(object : BillingClientStateListener {
            override fun onBillingSetupFinished(billingResult: BillingResult) {
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    Log.d(TAG, "BillingHelperAiLearning => Google Billing is Connected")
                    fetchAllBillingInAppsAvailableFromConsole() /*available on console*/
                    fetchUserPurchasedInAppsFromConsole()  /*user has purchased*/
                }
            }

            override fun onBillingServiceDisconnected() {
                Log.d(TAG, "BillingHelperAiLearning => Google Billing is  Disconnected")
            }
        })
    }

    private fun fetchAllBillingInAppsAvailableFromConsole() {
        val skuListToQuery = ArrayList<String>()
        skuListToQuery.add("remove_ads")
        val params = SkuDetailsParams.newBuilder()
        params.setSkusList(skuListToQuery).setType(BillingClient.SkuType.INAPP)
        googleBillingClientAiLearning?.querySkuDetailsAsync(
            params.build()
        ) { _, skuDetails -> //Log.i(TAG, "onSkuResponse ${result?.responseCode}")
            if (skuDetails != null) {
                for (skuDetail in skuDetails) {
                    listAvailableVideoDownloaderVidmarkPurchases.add(skuDetail)
                    Log.i(TAG, skuDetail.toString())
                }
            } else {
                Log.i(TAG, "BillingHelperAiLearning => No skus for this application")
            }
        }
    }

    fun fetchUserPurchasedInAppsFromConsole() {

        googleBillingClientAiLearning?.queryPurchasesAsync(
            BillingClient.SkuType.INAPP
        ) { billingResult, listPurchased ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                if (listPurchased.size > 0) {
                    for (singlePurchase in listPurchased) {
                        if (singlePurchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
                            Log.d(TAG, "BillingHelperAiLearning => Product Purchased: ${singlePurchase.skus[0]}")
                            SubscriptionUtils.saveSubscriptionStatus(activityContext,true)

                        } else {
                            SubscriptionUtils.saveSubscriptionStatus(activityContext,false)
                            Log.d(TAG, "BillingHelperAiLearning => Product Not Purchased: ${singlePurchase.skus[0]}")
                        }
                    }
                } else {
                    Log.d(TAG, "BillingHelperAiLearning => Array List Purchase Null$listPurchased")
                }
            } else {
                Log.d(TAG, "BillingHelperAiLearning => Billing Checker Failed 1: ${billingResult.responseCode}")
            }
        }

    }

    fun purchaseInAppAdsPackageFromConsole() {
        Log.d(TAG, "BillingHelperAiLearning => Going to purchase ads_purchase")
        Log.d(TAG, "BillingHelperAiLearning => purchase ${listAvailableVideoDownloaderVidmarkPurchases.size}")
        if (listAvailableVideoDownloaderVidmarkPurchases.size > 0) {
            try {
                val flowParams = BillingFlowParams.newBuilder()
                    .setSkuDetails(listAvailableVideoDownloaderVidmarkPurchases[0])
                    .build()
                val responseCode =
                    googleBillingClientAiLearning?.launchBillingFlow(
                        activityContext as Activity,
                        flowParams
                    )?.responseCode
                Log.d(TAG, "BillingHelperAiLearning => Google Billing Response : $responseCode")
            } catch (e: Exception) {
                Log.d(TAG, "BillingHelperAiLearning => Exception ${e.localizedMessage}")
            }
        } else {
            Log.d(TAG, "BillingHelperAiLearning => Nothing to purchase for google billing")
        }
    }

    override fun onPurchasesUpdated(
        billingResult: BillingResult,
        purchases: MutableList<Purchase>?
    ) {
        if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && purchases != null) {
            for (purchase in purchases) {
                Log.d(TAG, "BillingHelperAiLearning => onPurchases Successfully Purchased : " + purchase.skus[0])
                handlePurchase(purchase)
            }
        } else if (billingResult.responseCode == BillingClient.BillingResponseCode.USER_CANCELED) {
            Log.d(TAG, "BillingHelperAiLearning => Google Billing Cancelled")
        } else if (billingResult.responseCode == BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED) {
            Log.d(TAG, "BillingHelperAiLearning => Google Billing Purchased Already")
            Toast.makeText(
                activityContext,
                "You have already purchased this item",
                Toast.LENGTH_LONG
            )
                .show()
        } else {
            Log.d(TAG, "BillingHelperAiLearning => Google billing other error " + billingResult.responseCode)
        }
    }

    private val purchaseAcknowledgedListener: AcknowledgePurchaseResponseListener =
        AcknowledgePurchaseResponseListener { p0 ->
            Log.d(TAG, "BillingHelperAiLearning => Success Acknowledged : ${p0.responseCode}  :${p0.debugMessage}")
            fetchUserPurchasedInAppsFromConsole()
        }

    private fun handlePurchase(purchase: Purchase) {
        if (purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
            if (!purchase.isAcknowledged) {
                Log.d(TAG, "BillingHelperAiLearning => Process acknowledging: ${purchase.skus[0]}")
                val acknowledgeParameters = AcknowledgePurchaseParams.newBuilder()
                    .setPurchaseToken(purchase.purchaseToken)
                    .build()
                googleBillingClientAiLearning?.acknowledgePurchase(
                    acknowledgeParameters,
                    purchaseAcknowledgedListener
                )
            }
        }
    }
}