package com.daniloclemente.pulsenews.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Switch
import androidx.wear.compose.material.Text
import com.daniloclemente.pulsenews.presentation.theme.PulseNewsTheme

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var settings by remember { mutableStateOf(UserSettings()) }
    val scrollState = rememberScrollState()
    
    LaunchedEffect(Unit) {
        settings = SettingsManager.getSettings(context)
    }
    
    PulseNewsTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colors.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Título
                Text(
                    text = "Configurações",
                    style = MaterialTheme.typography.body1,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
                
                // Fonte atual
                Text(
                    text = "Fonte: ${settings.selectedSource}",
                    style = MaterialTheme.typography.body2,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                // Lista de categorias com toggles
                Text(
                    text = "Categorias:",
                    style = MaterialTheme.typography.body2,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                // Geral
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Geral")
                    Switch(
                        checked = settings.enabledCategories.contains("geral"),
                        onCheckedChange = { isChecked ->
                            SettingsManager.toggleCategory(context, "geral", isChecked)
                            settings = settings.copy(
                                enabledCategories = if (isChecked) {
                                    settings.enabledCategories + "geral"
                                } else {
                                    settings.enabledCategories - "geral"
                                }
                            )
                        }
                    )
                }
                
                // Mundo
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Mundo")
                    Switch(
                        checked = settings.enabledCategories.contains("mundo"),
                        onCheckedChange = { isChecked ->
                            SettingsManager.toggleCategory(context, "mundo", isChecked)
                            settings = settings.copy(
                                enabledCategories = if (isChecked) {
                                    settings.enabledCategories + "mundo"
                                } else {
                                    settings.enabledCategories - "mundo"
                                }
                            )
                        }
                    )
                }
                
                // Finanças
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Finanças")
                    Switch(
                        checked = settings.enabledCategories.contains("financas"),
                        onCheckedChange = { isChecked ->
                            SettingsManager.toggleCategory(context, "financas", isChecked)
                            settings = settings.copy(
                                enabledCategories = if (isChecked) {
                                    settings.enabledCategories + "financas"
                                } else {
                                    settings.enabledCategories - "financas"
                                }
                            )
                        }
                    )
                }
                
                // Botão Voltar
                Button(
                    onClick = onNavigateBack,
                    modifier = Modifier
                        .fillMaxSize(0.8f)
                        .padding(horizontal = 4.dp, vertical = 16.dp)
                ) {
                    Text("Voltar")
                }
                
                // Espaçamento adicional
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.padding(16.dp))
            }
        }
    }
}
