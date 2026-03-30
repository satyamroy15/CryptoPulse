package com.example.cryptopulse.feature_crypto.presentation.state

sealed class CryptoState {
    object Loading : CryptoState()
    data class Success(val name: String, val price: Double) : CryptoState()
    data class Error(val message: String) : CryptoState()
}