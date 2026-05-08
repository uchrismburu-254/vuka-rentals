package com.example.vukacarrental.data.api

import com.example.vukacarrental.data.model.AccessTokenResponse
import com.example.vukacarrental.data.model.STKPushRequest
import com.example.vukacarrental.data.model.STKPushResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface DarajaApi {
    @GET("oauth/v1/generate?grant_type=client_credentials")
    suspend fun getAccessToken(
        @Header("Authorization") authHeader: String
    ): Response<AccessTokenResponse>

    @POST("mpesa/stkpush/v1/processrequest")
    suspend fun sendSTKPush(
        @Header("Authorization") authHeader: String,
        @Body request: STKPushRequest
    ): Response<STKPushResponse>
}
