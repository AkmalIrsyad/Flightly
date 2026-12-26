package com.hexalomix.flightly.data.local

import com.hexalomix.flightly.domain.model.Airport
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AirportDataSource @Inject constructor() {
    val airports = listOf(
        Airport("CDG", "Charles de Gaulle Airport", "Paris", "France"),
        Airport("AUS", "Austin-Bergstrom International Airport", "Austin", "USA"),
        Airport("CGK", "Soekarno-Hatta International Airport", "Jakarta", "Indonesia"),
        Airport("HLP", "Halim Perdanakusuma Airport", "Jakarta", "Indonesia"),
        Airport("DPS", "I Gusti Ngurah Rai International Airport", "Denpasar / Bali", "Indonesia"),
        Airport("SUB", "Juanda International Airport", "Surabaya", "Indonesia"),
        Airport("YIA", "Yogyakarta International Airport", "Yogyakarta", "Indonesia"),
        Airport("KNO", "Kualanamu International Airport", "Medan", "Indonesia"),
        Airport("SIN", "Singapore Changi Airport", "Singapore", "Singapore"),
        Airport("KUL", "Kuala Lumpur International Airport", "Kuala Lumpur", "Malaysia"),
        Airport("HND", "Haneda Airport", "Tokyo", "Japan"),
        Airport("NRT", "Narita International Airport", "Tokyo", "Japan"),
        Airport("ICN", "Incheon International Airport", "Seoul", "South Korea"),
        Airport("LHR", "Heathrow Airport", "London", "United Kingdom"),
        Airport("JFK", "John F. Kennedy International Airport", "New York", "USA"),
        Airport("DXB", "Dubai International Airport", "Dubai", "UAE"),
        Airport("SYD", "Sydney Kingsford Smith Airport", "Sydney", "Australia")
    )
}
