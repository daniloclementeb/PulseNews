package com.daniloclemente.pulsenews.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import com.daniloclemente.pulsenews.presentation.theme.PulseNewsTheme

@Composable
fun MainScreen(
    onNavigateToNews: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    PulseNewsTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colors.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Título do app
                Text(
                    text = "Pulse News",
                    style = MaterialTheme.typography.body1,
                    modifier = Modifier.padding(bottom = 32.dp)
                )
                
                // Botão Buscar Notícias
                Button(
                    onClick = onNavigateToNews,
                    modifier = Modifier
                        .fillMaxSize(0.8f)
                        .padding(horizontal = 4.dp, vertical = 8.dp)
                ) {
                    Text("Buscar Notícias")
                }
                
                // Botão Configuração
                Button(
                    onClick = onNavigateToSettings,
                    modifier = Modifier
                        .fillMaxSize(0.8f)
                        .padding(horizontal = 4.dp, vertical = 8.dp)
                ) {
                    Text("Configuração")
                }
                
                // Espaçamento adicional para facilitar o scroll
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(16.dp))
            }
        }
    }
}
