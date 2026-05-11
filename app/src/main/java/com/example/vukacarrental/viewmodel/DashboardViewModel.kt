package com.example.vukacarrental.viewmodel

import androidx.lifecycle.ViewModel
import com.example.vukacarrental.data.model.Booking
import com.example.vukacarrental.data.repository.BookingRepository
import kotlinx.coroutines.flow.StateFlow

class DashboardViewModel : ViewModel() {
    val bookings: StateFlow<List<Booking>> = BookingRepository.bookings

    fun removeBooking(booking: Booking) {
        BookingRepository.removeBooking(booking)
    }
}
