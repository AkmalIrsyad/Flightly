package com.hexalomix.flightly.domain.repository

import com.hexalomix.flightly.domain.model.Airport
import com.hexalomix.flightly.domain.model.FlightOption

interface FlightRepository {
    suspend fun searchFlights(
        departureId: String,
        arrivalId: String,
        outboundDate: String,
        apiKey: String
    ): Result<List<FlightOption>>

    fun searchAirports(query: String): List<Airport>
}
