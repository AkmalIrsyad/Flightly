package com.hexalomix.flightly.data.remote

import com.hexalomix.flightly.data.remote.dto.FlightResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface FlightApiService {
    @GET("search.json")
    suspend fun getFlights(
        @Query("engine") engine: String = "google_flights",
        @Query("departure_id") departureId: String,
        @Query("arrival_id") arrivalId: String,
        @Query("outbound_date") outboundDate: String,
        @Query("currency") currency: String = "USD",
        @Query("type") type: Int = 2, // 2 = One way
        @Query("api_key") apiKey: String
    ): FlightResponseDto
}
