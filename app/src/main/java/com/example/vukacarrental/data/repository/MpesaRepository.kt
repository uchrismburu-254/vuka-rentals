package com.example.vukacarrental.data.repository

import com.example.vukacarrental.data.api.DarajaApi
import com.example.vukacarrental.data.model.STKPushRequest
import com.example.vukacarrental.data.model.STKPushResponse
import com.example.vukacarrental.utils.Constants
import com.example.vukacarrental.utils.DarajaUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MpesaRepository(private val apiService: DarajaApi) {

    suspend fun initiateSTKPush(
        phoneNumber: String,
        amount: Int,
        accountReference: String,
        carName: String = "",
        carType: String = "",
        carPlate: String = "",
        duration: String = ""
    ): Result<STKPushResponse> {
        return withContext(Dispatchers.IO) {
            try {
                // 1. Get Access Token
                val authHeader = DarajaUtils.getAuthHeader(Constants.CONSUMER_KEY, Constants.CONSUMER_SECRET)
                val tokenResponse = apiService.getAccessToken(authHeader)
                
                if (!tokenResponse.isSuccessful || tokenResponse.body() == null) {
                    return@withContext Result.failure(Exception("Failed to get access token: ${tokenResponse.errorBody()?.string()}"))
                }
                
                val accessToken = tokenResponse.body()!!.accessToken
                val bearerHeader = "Bearer $accessToken"
                
                // 2. Prepare STK Push Request
                val timestamp = DarajaUtils.getTimestamp()
                val password = DarajaUtils.getPassword(Constants.BUSINESS_SHORT_CODE, Constants.PASSKEY, timestamp)
                
                // Use Car Name as Account Ref (12 chars max, no spaces)
                val displayRef = if (carName.isNotEmpty()) carName.replace(" ", "").take(12) else accountReference.take(12)
                
                // Detailed description (100 chars max)
                val desc = "Rent $carName ($carPlate) for $duration hours".take(100)

                val request = STKPushRequest(
                    businessShortCode = Constants.BUSINESS_SHORT_CODE,
                    password = password,
                    timestamp = timestamp,
                    transactionType = "CustomerPayBillOnline",
                    amount = amount,
                    partyA = phoneNumber,
                    partyB = Constants.BUSINESS_SHORT_CODE,
                    phoneNumber = phoneNumber,
                    callBackURL = Constants.CALLBACK_URL,
                    accountReference = displayRef,
                    transactionDesc = desc
                )
                
                // 3. Send STK Push
                val stkResponse = apiService.sendSTKPush(bearerHeader, request)
                
                if (stkResponse.isSuccessful && stkResponse.body() != null) {
                    Result.success(stkResponse.body()!!)
                } else {
                    Result.failure(Exception("STK Push failed: ${stkResponse.errorBody()?.string()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
