package com.example.vukacarrental.data.api

import com.example.vukacarrental.data.model.*
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("api/cars/")
    suspend fun getCars(): Response<List<CarResponse>>

    @POST("api/cars/")
    suspend fun addCar(@Body car: CarResponse): Response<CarResponse>

    @POST("api/payments/initiate/")
    suspend fun initiateStkPush(@Body request: MpesaRequest): Response<MpesaResponse>
}
