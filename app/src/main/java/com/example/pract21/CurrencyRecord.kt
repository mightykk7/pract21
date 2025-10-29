package com.example.pract21

data class CurrencyRecord(
    val id: Long = System.currentTimeMillis(),
    var currencyCode: String = "USD",
    var rate: Double = 0.0,
    var date: Long = System.currentTimeMillis() // хранение timestamp
)
