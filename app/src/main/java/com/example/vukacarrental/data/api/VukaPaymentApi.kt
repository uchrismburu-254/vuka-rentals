package com.example.vukacarrental.data.api

import com.example.vukacarrental.data.model.PaymentData
import com.example.vukacarrental.data.model.PaymentResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface VukaPaymentApi {
    @POST("api/payments/initiate/")
    suspend fun sendPaymentRequest(@Body data: PaymentData): Response<PaymentResponse>
}
