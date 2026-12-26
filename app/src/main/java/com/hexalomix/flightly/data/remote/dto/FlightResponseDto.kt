package com.hexalomix.flightly.data.remote.dto
import com.google.gson.annotations.SerializedName

data class FlightResponseDto(
    @SerializedName("best_flights") val bestFlights: List<FlightGroupDto>? = emptyList(),
    @SerializedName("other_flights") val otherFlights: List<FlightGroupDto>? = emptyList(),
    @SerializedName("error") val error: String? = null
)

data class FlightGroupDto(
    @SerializedName("flights") val flights: List<FlightSegmentDto> = emptyList(),
    @SerializedName("total_duration") val totalDuration: Int = 0,
    @SerializedName("price") val price: Int = 0,
    @SerializedName("airline_logo") val airlineLogo: String? = null
)

data class FlightSegmentDto(
    @SerializedName("departure_airport") val departureAirport: AirportTimeDto,
    @SerializedName("arrival_airport") val arrivalAirport: AirportTimeDto,
    @SerializedName("airline") val airline: String,
    @SerializedName("airline_logo") val airlineLogo: String? = null,
    @SerializedName("flight_number") val flightNumber: String? = null,
    @SerializedName("travel_class") val travelClass: String? = null
)

data class AirportTimeDto(
    @SerializedName("name") val name: String,
    @SerializedName("id") val id: String,
    @SerializedName("time") val time: String
)
