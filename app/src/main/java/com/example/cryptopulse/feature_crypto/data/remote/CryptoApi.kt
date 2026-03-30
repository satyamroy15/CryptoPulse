package com.example.cryptopulse.feature_crypto.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface CryptoApi {

    @GET("simple/price")
    suspend fun getPrice(
        @Query("ids") ids: String,
        @Query("vs_currencies") currency: String
    ): Map<String, Map<String, Double>>
}