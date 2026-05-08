package com.example.vukacarrental.data.repository

import com.example.vukacarrental.data.model.Booking
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object BookingRepository {
    private val _bookings = MutableStateFlow<List<Booking>>(emptyList())
    val bookings: StateFlow<List<Booking>> = _bookings

    fun addBooking(booking: Booking) {
        val currentList = _bookings.value.toMutableList()
        currentList.add(booking)
        _bookings.value = currentList
    }

    fun removeBooking(booking: Booking) {
        val currentList = _bookings.value.toMutableList()
        currentList.remove(booking)
        _bookings.value = currentList
    }
}
