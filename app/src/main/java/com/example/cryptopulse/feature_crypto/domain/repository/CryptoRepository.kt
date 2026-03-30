package com.example.cryptopulse.feature_crypto.domain.repository

import com.example.cryptopulse.feature_crypto.domain.model.CryptoPrice

interface CryptoRepository {
    suspend fun getPrice(): CryptoPrice
}