package com.example.cryptopulse.feature_crypto.data.remote

import com.example.cryptopulse.core.network.RetrofitInstance

object CryptoApiService {

    val api: CryptoApi by lazy {
        RetrofitInstance.retrofit.create(CryptoApi::class.java)
    }
}