package com.example.cryptocurrencyapp.data
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CoinDto(
    val id: String,
    val name: String,
    val symbol: String,
    @SerialName("price_usd")
    val priceUsd: String,
    @SerialName("percent_change_24h")
    val changePercent24h: String,
    @SerialName("market_cap_usd")
    val marketCapUsd: String,
    val rank: Int

)

