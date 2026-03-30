package com.example.cryptopulse.feature_crypto.domain.usecase

import com.example.cryptopulse.feature_crypto.domain.model.CryptoPrice
import com.example.cryptopulse.feature_crypto.domain.repository.CryptoRepository

class GetCryptoPriceUseCase(
    private val repository: CryptoRepository
) {
    suspend operator fun invoke(): CryptoPrice {
        return repository.getPrice()
    }
}