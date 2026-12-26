package com.hexalomix.flightly.domain.model

data class Airport(
    val iataCode: String,
    val name: String,
    val city: String,
    val country: String
)
