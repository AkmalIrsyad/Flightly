package com.hexalomix.flightly.domain.usecase

import com.hexalomix.flightly.domain.model.FlightOption
import com.hexalomix.flightly.domain.repository.FlightRepository
import javax.inject.Inject

class SearchFlightsUseCase @Inject constructor(
    private val repository: FlightRepository
) {
    suspend operator fun invoke(
        departureId: String,
        arrivalId: String,
        outboundDate: String,
        apiKey: String
    ): Result<List<FlightOption>> {
        if (departureId.isBlank() || arrivalId.isBlank()) {
            return Result.failure(IllegalArgumentException("Bandara asal dan tujuan wajib diisi."))
        }
        return repository.searchFlights(departureId, arrivalId, outboundDate, apiKey)
    }
}
