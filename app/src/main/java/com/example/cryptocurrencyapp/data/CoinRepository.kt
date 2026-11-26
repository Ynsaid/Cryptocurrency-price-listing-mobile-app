package com.example.cryptocurrencyapp.data

import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType

class CoinRepository {

    private val api: CoinApi by lazy {
        val json = Json {
            ignoreUnknownKeys = true
        }

        Retrofit.Builder()
            .baseUrl("https://api.coinlore.net/api/")
            .addConverterFactory(
                json.asConverterFactory("application/json".toMediaType())
            )
            .build()
            .create(CoinApi::class.java)
    }

    suspend fun getCoins(): List<Coin> {
        return try {
            val response = api.getCoins()

            response.data.map { dto ->
                Coin(
                    id = dto.id,
                    name = dto.name,
                    symbol = dto.symbol,
                    priceUsd = dto.priceUsd.toDoubleOrNull() ?: 0.0,
                    changePercent24h = dto.changePercent24h.toDoubleOrNull() ?: 0.0,
                    marketCapUsd = dto.marketCapUsd.toDoubleOrNull() ?: 0.0,
                    rank = dto.rank
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    suspend fun getBitcoinPrices(): List<Double> {
        return try {
            val history = api.getBitcoinHistory()
            val days = history.data ?: emptyList()
            days.takeLast(30).mapNotNull { day ->
                day.close ?: day.priceClose ?: day.price
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
