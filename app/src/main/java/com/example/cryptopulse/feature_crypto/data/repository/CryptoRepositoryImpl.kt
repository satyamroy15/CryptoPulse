package com.example.cryptopulse.feature_crypto.data.repository

import android.content.Context
import androidx.room.Room
import com.example.cryptopulse.feature_crypto.data.local.CryptoDatabase
import com.example.cryptopulse.feature_crypto.data.local.CryptoPriceEntity
import com.example.cryptopulse.feature_crypto.data.remote.CryptoApiService
import com.example.cryptopulse.feature_crypto.domain.model.CryptoPrice
import com.example.cryptopulse.feature_crypto.domain.repository.CryptoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

class CryptoRepositoryImpl(context: Context) : CryptoRepository {

    private val db = Room.databaseBuilder(
        context,
        CryptoDatabase::class.java,
        "crypto_db"
    ).build()

    private val dao = db.cryptoPriceDao()

    override suspend fun getPrice(): CryptoPrice {
        return try {
            // network
            val response = CryptoApiService.api.getPrice("bitcoin", "usd")
            val price = response["bitcoin"]?.get("usd") ?: 0.0

            val crypto = CryptoPrice(name = "Bitcoin", price = price)

            // local storage
            withContext(Dispatchers.IO) {
                dao.insertPrice(CryptoPriceEntity(name = crypto.name, price = crypto.price))
            }

            crypto

        } catch (e: IOException) {
            // Network failed, read from local
            val entity = withContext(Dispatchers.IO) { dao.getPrice("Bitcoin") }

            if (entity != null) {
                CryptoPrice(name = entity.name, price = entity.price)
            } else {
                throw e
            }
        }
    }
}