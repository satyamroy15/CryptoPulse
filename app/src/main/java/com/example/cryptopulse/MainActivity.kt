package com.example.cryptopulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.cryptopulse.feature_crypto.presentation.screen.CryptoScreen
import com.example.cryptopulse.ui.theme.CryptoPulseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CryptoPulseTheme {
                CryptoScreen()
            }
        }
    }
}