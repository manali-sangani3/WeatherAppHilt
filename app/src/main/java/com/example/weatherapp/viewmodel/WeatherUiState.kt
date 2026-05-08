package com.example.weatherapp.viewmodel

import com.example.weatherapp.model.WeatherInfo

sealed class WeatherUiState {
    data object Loading : WeatherUiState()
    data class Success(val weatherInfo: WeatherInfo) : WeatherUiState()
    data class Error(val errorMessage: String) : WeatherUiState()

}