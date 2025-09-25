package com.daniloclemente.pulsenews.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import com.daniloclemente.pulsenews.presentation.theme.PulseNewsTheme
import kotlinx.coroutines.launch

@Composable
fun NewsScreen(
    onNavigateBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var news by remember { mutableStateOf<NewsArticle>(NewsArticle(Canal(emptyList()))) }
    var isLoading by remember { mutableStateOf(true) }
    var settings by remember { mutableStateOf(UserSettings()) }
    val pagerState = rememberPagerState(pageCount = { news.channel.item.size })
    
    LaunchedEffect(Unit) {
        settings = SettingsManager.getSettings(context)
        scope.launch {
            try {
                // Limpar cache expirado
                NewsServiceManager.clearExpiredCache(context)
                
                // Carregar notícias de todas as categorias habilitadas (máximo 5 por categoria)
                val allNews = mutableListOf<Item>()
                
                if (settings.enabledCategories.contains("geral")) {
                    val geralNews = NewsServiceManager.getNewsWithCache(context, "geral", 5)
                    allNews.addAll(geralNews.channel.item)
                }
                
                if (settings.enabledCategories.contains("mundo")) {
                    val mundoNews = NewsServiceManager.getNewsWithCache(context, "mundo", 5)
                    allNews.addAll(mundoNews.channel.item)
                }
                
                if (settings.enabledCategories.contains("financas")) {
                    val financasNews = NewsServiceManager.getNewsWithCache(context, "financas", 5)
                    allNews.addAll(financasNews.channel.item)
                }
                
                // Se nenhuma categoria estiver habilitada, usar geral como fallback
                if (allNews.isEmpty()) {
                    val fallbackNews = NewsServiceManager.getNewsWithCache(context, "geral", 5)
                    allNews.addAll(fallbackNews.channel.item)
                }
                
                news = NewsArticle(Canal(allNews))
            } catch (e: Exception) {
                // Em produção, trate o erro (mostrar alerta, fallback, etc.)
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }
    if (isLoading) {
        PulseNewsTheme {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colors.background),
                contentAlignment = Alignment.Center
            ) {
                Text("Aqui aparecem as notícias 📰")
            }
        }
    } else if(news.channel.item.isEmpty()){
        PulseNewsTheme {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colors.background),
                contentAlignment = Alignment.Center
            ) {
                Text("Nada 📰")
            }
        }
    } else {
        PulseNewsTheme {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colors.background)
            ) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    val article = news.channel.item[page]
                    val context = LocalContext.current
                    val scrollState = rememberScrollState()
                    
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(scrollState)
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Espaçamento superior para telas redondas
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        // Título da notícia - otimizado para telas redondas
                        Text(
                            text = article.title,
                            maxLines = 4,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
                            style = MaterialTheme.typography.body1
                        )

                        // Espaçamento entre título e botões
                        Spacer(modifier = Modifier.height(12.dp))

                        // Botão Acessar Notícia (sempre visível)
                        Button(
                            onClick = {
                                // Abre link no navegador
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(article.link))
                                context.startActivity(intent)
                            },
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .padding(horizontal = 4.dp)
                        ) {
                            Text("Acessar")
                        }

                        // Espaçamento para scroll
                        Spacer(modifier = Modifier.height(20.dp))

                        // Botão Remover Notícia (visível após scroll)
                        Button(
                            onClick = {
                                // Remove a notícia da lista
                                val updatedItems = news.channel.item.toMutableList()
                                updatedItems.removeAt(page)
                                news = news.copy(channel = news.channel.copy(item = updatedItems))
                            },
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .padding(horizontal = 4.dp)
                        ) {
                            Text("Remover")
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
                        
                        // Espaçamento adicional para facilitar o scroll em telas redondas
                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }
            }
        }
    }

}