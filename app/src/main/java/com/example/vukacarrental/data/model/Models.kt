package com.example.vukacarrental.data.model

import com.google.gson.annotations.SerializedName

data class CarResponse(
    val id: Int,
    val name: String,
    val type: String,
    val pricePerDay: Double,
    val imageUrl: String?,
    val description: String,
    val images: List<String>? = null,
    val plate: String? = null
)

data class MpesaRequest(
    @SerializedName("phone_number") val phoneNumber: String,
    val amount: Double,
    @SerializedName("account_reference") val accountReference: String,
    val email: String = "uchrismburu@gmail.com"
)

data class MpesaResponse(
    val status: String,
    val message: String,
    @SerializedName("checkout_request_id") val checkoutRequestId: String?
)

data class PaymentData(
    val phone: String,
    val amount: Double,
    val reference: String
)

data class PaymentResponse(
    val status: String,
    val message: String
)

data class Booking(
    val carId: Int,
    val carName: String,
    val carType: String,
    val price: Double,
    val imageUrl: String?,
    val bookingDate: String,
    val expiryTimestamp: Long, // Added for timer
    val status: String = "Confirmed"
)
