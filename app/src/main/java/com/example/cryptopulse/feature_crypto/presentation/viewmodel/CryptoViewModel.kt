package com.example.cryptopulse.feature_crypto.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cryptopulse.feature_crypto.data.repository.CryptoRepositoryImpl
import com.example.cryptopulse.feature_crypto.domain.usecase.GetCryptoPriceUseCase
import com.example.cryptopulse.feature_crypto.presentation.state.CryptoState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CryptoViewModel : ViewModel() {

    private val useCase = GetCryptoPriceUseCase(CryptoRepositoryImpl())

    private val _state = MutableStateFlow<CryptoState>(CryptoState.Loading)
    val state: StateFlow<CryptoState> = _state

    init {
        fetchPrice()
    }

    fun fetchPrice() {
        viewModelScope.launch {
            _state.value = CryptoState.Loading

            try {
                val result = useCase()
                _state.value = CryptoState.Success(
                    name = result.name,
                    price = result.price
                )
            } catch (e: Exception) {
                _state.value = CryptoState.Error(
                    message = e.message ?: "Unknown error"
                )
            }
        }
    }
}