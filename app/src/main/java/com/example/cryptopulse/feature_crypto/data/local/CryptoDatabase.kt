package com.example.cryptopulse.feature_crypto.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [CryptoPriceEntity::class], version = 1)
abstract class CryptoDatabase : RoomDatabase() {
    abstract fun cryptoPriceDao(): CryptoPriceDao
}