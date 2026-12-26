package com.hexalomix.flightly.presentation

import com.hexalomix.flightly.domain.model.Airport
import com.hexalomix.flightly.domain.model.FlightOption

data class FlightUiState(
    val departureAirport: Airport = Airport("CDG", "Charles de Gaulle Airport", "Paris", "France"),
    val arrivalAirport: Airport = Airport("AUS", "Austin-Bergstrom International Airport", "Austin", "USA"),
    val outboundDate: String = "2026-12-26",
    val flights: List<FlightOption> = emptyList(),
    val filteredAirports: List<Airport> = emptyList(),
    val airportQuery: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
