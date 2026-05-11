package com.example.vukacarrental.data.api

import com.example.vukacarrental.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @GET("api/cars/")
    suspend fun getCars(): Response<List<CarResponse>>

    @GET("api/cars/{id}/")
    suspend fun getCar(@Path("id") id: Int): Response<CarResponse>

    @POST("api/cars/")
    suspend fun addCar(@Body car: CarResponse): Response<CarResponse>

    @PUT("api/cars/{id}/")
    suspend fun updateCar(@Path("id") id: Int, @Body car: CarResponse): Response<CarResponse>

    @DELETE("api/cars/{id}/")
    suspend fun deleteCar(@Path("id") id: Int): Response<Unit>

    @POST("api/payments/initiate/")
    suspend fun initiateStkPush(@Body request: MpesaRequest): Response<MpesaResponse>

    // Booking CRUD
    @GET("api/bookings/")
    suspend fun getBookings(): Response<List<Booking>>

    @POST("api/bookings/")
    suspend fun createBooking(@Body booking: Booking): Response<Booking>

    @DELETE("api/bookings/{id}/")
    suspend fun cancelBooking(@Path("id") id: Int): Response<Unit>
}
