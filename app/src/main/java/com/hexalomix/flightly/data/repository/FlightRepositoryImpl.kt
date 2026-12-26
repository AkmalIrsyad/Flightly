package com.hexalomix.flightly.data.repository

import com.hexalomix.flightly.data.local.AirportDataSource
import com.hexalomix.flightly.data.remote.FlightApiService
import com.hexalomix.flightly.data.remote.dto.FlightGroupDto
import com.hexalomix.flightly.domain.model.Airport
import com.hexalomix.flightly.domain.model.FlightOption
import com.hexalomix.flightly.domain.repository.FlightRepository
import javax.inject.Inject

class FlightRepositoryImpl @Inject constructor(
    private val apiService: FlightApiService,
    private val airportDataSource: AirportDataSource
) : FlightRepository {

    override suspend fun searchFlights(
        departureId: String,
        arrivalId: String,
        outboundDate: String,
        apiKey: String
    ): Result<List<FlightOption>> {
        return try {
            val response = apiService.getFlights(
                departureId = departureId,
                arrivalId = arrivalId,
                outboundDate = outboundDate,
                apiKey = apiKey
            )

            if (response.error != null) {
                return Result.failure(Exception(response.error))
            }

            val combined = (response.bestFlights ?: emptyList()) + (response.otherFlights ?: emptyList())
            val mapped = combined.mapNotNull { it.toDomain() }
            Result.success(mapped)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun searchAirports(query: String): List<Airport> {
        if (query.isBlank()) return airportDataSource.airports
        return airportDataSource.airports.filter {
            it.iataCode.contains(query, ignoreCase = true) ||
                it.name.contains(query, ignoreCase = true) ||
                it.city.contains(query, ignoreCase = true) ||
                it.country.contains(query, ignoreCase = true)
        }
    }

    private fun FlightGroupDto.toDomain(): FlightOption? {
        val firstSegment = flights.firstOrNull() ?: return null
        val lastSegment = flights.lastOrNull() ?: firstSegment
        return FlightOption(
            airline = firstSegment.airline,
            airlineLogo = airlineLogo ?: firstSegment.airlineLogo.orEmpty(),
            flightNumber = firstSegment.flightNumber.orEmpty(),
            departureAirport = firstSegment.departureAirport.id,
            departureTime = firstSegment.departureAirport.time.substringAfter(" "),
            arrivalAirport = lastSegment.arrivalAirport.id,
            arrivalTime = lastSegment.arrivalAirport.time.substringAfter(" "),
            totalDurationMinutes = totalDuration,
            priceUsd = price,
            travelClass = firstSegment.travelClass ?: "Economy",
            stops = (flights.size - 1).coerceAtLeast(0)
        )
    }
}
