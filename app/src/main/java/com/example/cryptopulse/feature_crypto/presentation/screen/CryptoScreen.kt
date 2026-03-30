package com.example.cryptopulse.feature_crypto.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cryptopulse.feature_crypto.presentation.state.CryptoState
import com.example.cryptopulse.feature_crypto.presentation.viewmodel.CryptoViewModel

@Composable
fun CryptoScreen() {

    val vm: CryptoViewModel = viewModel()
    val state by vm.state.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center,

        ) {
        when (state) {

            is CryptoState.Loading -> {
                CircularProgressIndicator()
            }

            is CryptoState.Success -> {
                val data = state as CryptoState.Success

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${data.name}: $${data.price}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = { vm.fetchPrice() }) {
                        Text("Refresh")
                    }
                }
            }

            is CryptoState.Error -> {
                val error = state as CryptoState.Error

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = error.message,
                        color = Color.Red
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(onClick = { vm.fetchPrice() }) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}