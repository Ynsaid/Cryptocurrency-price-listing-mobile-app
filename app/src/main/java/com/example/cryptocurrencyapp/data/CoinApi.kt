package com.example.cryptocurrencyapp.data

import retrofit2.http.GET

interface CoinApi {
    @GET("tickers/?start=0&limit=100")
    suspend fun getCoins(): CoinResponseDto

    @GET("coin/ohlcv/?coin=90")
    suspend fun getBitcoinHistory(): BitcoinHistoryDto
}
