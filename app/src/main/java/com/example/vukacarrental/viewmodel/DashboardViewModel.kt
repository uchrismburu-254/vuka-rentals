package com.example.vukacarrental.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vukacarrental.data.model.Booking
import com.example.vukacarrental.data.repository.BookingRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {
    val bookings: StateFlow<List<Booking>> = BookingRepository.bookings

    fun removeBooking(booking: Booking) {
        BookingRepository.removeBooking(booking