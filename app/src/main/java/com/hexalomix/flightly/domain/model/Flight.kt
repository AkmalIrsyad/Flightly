package com.hexalomix.flightly.domain.model

data class FlightOption(
    val airline: String,
    val airlineLogo: String,
    val flightNumber: String,
    val departureAirport: String,
    val departureTime: String,
    val arrivalAirport: String,
    val arrivalTime: String,
    val totalDurationMinutes: Int,
    val priceUsd: Int,
    val travelClass: String,
    val stops: Int
)
