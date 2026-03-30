package com.example.cryptopulse.feature_crypto.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crypto_price")
data class CryptoPriceEntity(
    @PrimaryKey val name: String,
    val price: Double
)