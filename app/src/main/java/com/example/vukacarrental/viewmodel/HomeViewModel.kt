package com.example.vukacarrental.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.vukacarrental.data.api.ApiService
import com.example.vukacarrental.data.model.CarResponse
import com.example.vukacarrental.data.repository.CarRepository
import kotlinx.coroutines.launch

class HomeViewModel(private val apiService: ApiService) : ViewModel() {

    private val _cars = MutableLiveData<List<CarResponse>>()
    val cars: LiveData<List<CarResponse>> = _cars

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        // Observe repository for local updates (e.g. from Admin)
        viewModelScope.launch {
            CarRepository.cars.collect { updatedCars ->
                if (updatedCars.isNotEmpty()) {
                    _cars.postValue(updatedCars)
                }
            }
        }
        fetchCars()
    }

    fun fetchCars() {
        _isLoading.postValue(true)
        viewModelScope.launch {
            try {
                val response = apiService.getCars()
                if (response.isSuccessful && !response.body().isNullOrEmpty()) {
                    val remoteCars = response.body()!!
                    CarRepository.setCars(remoteCars)
                    _cars.postValue(remoteCars)
                } else {
                    val localFleet = CarRepository.getSampleFleet()
                    CarRepository.setCars(localFleet)
                    _cars.postValue(localFleet)
                    if (!response.isSuccessful) {
                        _error.postValue("Using offline fleet (Error: ${response.code()})")
                    }
                }
            } catch (e: Exception) {
                val localFleet = CarRepository.getSampleFleet()
                CarRepository.setCars(localFleet)
                _cars.postValue(localFleet)
                _error.postValue("Using offline fleet (${e.message})")
            } finally {
                _isLoading.postValue(false)
            }
        }
    }
}

class HomeViewModelFactory(private val apiService: ApiService) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(apiService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
