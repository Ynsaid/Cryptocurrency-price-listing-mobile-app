package com.example.cryptocurrencyapp.data

data class Coin(
    val id: String,
    val name: String,
    val symbol: String,
    val priceUsd: Double,
    val changePercent24h: Double,
    val marketCapUsd: Double,
    val rank: Int
)