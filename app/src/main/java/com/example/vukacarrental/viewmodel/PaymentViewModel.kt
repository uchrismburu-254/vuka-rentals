package com.example.vukacarrental.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vukacarrental.data.model.STKPushResponse
import com.example.vukacarrental.data.repository.MpesaRepository
import kotlinx.coroutines.launch

class PaymentViewModel(private val repository: MpesaRepository) : ViewModel() {

    private val _paymentStatus = MutableLiveData<Result<STKPushResponse>>()
    val paymentStatus: LiveData<Result<STKPushResponse>> = _paymentStatus

    fun pay(phoneNumber: String, amount: Int, reference: String, carName: String = "", carType: String = "", carPlate: String = "", duration: String = "") {
        viewModelScope.launch {
            val result = repository.initiateSTKPush(phoneNumber, amount, reference, carName, carType, carPlate, duration)
            _paymentStatus.value = result
        }
    }
}
