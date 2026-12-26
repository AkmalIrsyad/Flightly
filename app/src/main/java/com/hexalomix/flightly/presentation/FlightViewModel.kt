package com.hexalomix.flightly.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hexalomix.flightly.domain.model.Airport
import com.hexalomix.flightly.domain.repository.FlightRepository
import com.hexalomix.flightly.domain.usecase.SearchFlightsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FlightViewModel @Inject constructor(
    private val searchFlightsUseCase: SearchFlightsUseCase,
    private val repository: FlightRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(FlightUiState())
    val uiState: StateFlow<FlightUiState> = _uiState.asStateFlow()

    // Ganti dengan API Key dari serpapi.com/dashboard
    private val serpApiKey = "MASUKKAN_API_KEY_SERPAPI_KAMU"

    init {
        _uiState.update { it.copy(filteredAirports = repository.searchAirports("")) }
    }

    fun onAirportQueryChange(query: String) {
        _uiState.update {
            it.copy(
                airportQuery = query,
                filteredAirports = repository.searchAirports(query)
            )
        }
    }

    fun selectDepartureAirport(airport: Airport) {
        _uiState.update { it.copy(departureAirport = airport, airportQuery = "") }
    }

    fun selectArrivalAirport(airport: Airport) {
        _uiState.update { it.copy(arrivalAirport = airport, airportQuery = "") }
    }

    fun swapAirports() {
        _uiState.update {
            it.copy(
                departureAirport = it.arrivalAirport,
                arrivalAirport = it.departureAirport
            )
        }
    }

    fun updateDate(newDate: String) {
        _uiState.update { it.copy(outboundDate = newDate) }
    }

    fun searchFlights() {
        val state = _uiState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = searchFlightsUseCase(
                departureId = state.departureAirport.iataCode,
                arrivalId = state.arrivalAirport.iataCode,
                outboundDate = state.outboundDate,
                apiKey = serpApiKey
            )
            result.onSuccess { list ->
                _uiState.update { it.copy(flights = list, isLoading = false) }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = error.localizedMessage ?: "Gagal memuat data penerbangan"
                    )
                }
            }
        }
    }
}
