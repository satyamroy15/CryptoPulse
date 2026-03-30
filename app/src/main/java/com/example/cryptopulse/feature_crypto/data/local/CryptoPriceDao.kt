package com.example.cryptopulse.feature_crypto.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CryptoPriceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrice(price: CryptoPriceEntity)

    @Query("SELECT * FROM crypto_price WHERE name = :name LIMIT 1")
    suspend fun getPrice(name: String): CryptoPriceEntity?
}