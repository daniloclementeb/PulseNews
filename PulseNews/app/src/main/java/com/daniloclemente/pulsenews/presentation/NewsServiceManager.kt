package com.daniloclemente.pulsenews.presentation

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object NewsServiceManager {
    suspend fun getNewsWithCache(
        context: Context,
        category: String,
        limit: Int = 5
    ): NewsArticle = withContext(Dispatchers.IO) {
        // Tentar buscar do cache primeiro
        val cachedNews = NewsCache.getCachedNews(context, category)
        if (cachedNews != null) {
            return@withContext limitNews(cachedNews, limit)
        }
        
        // Cache não encontrado ou expirado, buscar da API
        val freshNews = when (category) {
            "geral" -> NewsService.api.getG1News()
            "mundo" -> NewsService.api.getG1WorldNews()
            "financas" -> NewsService.api.getG1FinanceNews()
            else -> NewsService.api.getG1News()
        }
        
        // Salvar no cache
        NewsCache.saveCachedNews(context, category, freshNews)
        
        // Retornar notícias limitadas
        limitNews(freshNews, limit)
    }
    
    private fun limitNews(news: NewsArticle, limit: Int): NewsArticle {
        val limitedItems = news.channel.item.take(limit)
        return news.copy(channel = news.channel.copy(item = limitedItems))
    }
    
    suspend fun clearCache(context: Context) = withContext(Dispatchers.IO) {
        NewsCache.clearCache(context)
    }
    
    suspend fun clearExpiredCache(context: Context) = withContext(Dispatchers.IO) {
        NewsCache.clearExpiredCache(context)
    }
}
