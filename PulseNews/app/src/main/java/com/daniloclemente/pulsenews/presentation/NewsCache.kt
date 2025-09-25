package com.daniloclemente.pulsenews.presentation

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.concurrent.TimeUnit

data class CachedNews(
    val news: NewsArticle,
    val timestamp: Long
)

object NewsCache {
    private const val PREFS_NAME = "news_cache"
    private const val CACHE_DURATION_MINUTES = 60L
    private val gson = Gson()
    
    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    
    private fun isCacheValid(timestamp: Long): Boolean {
        val currentTime = System.currentTimeMillis()
        val cacheAge = currentTime - timestamp
        val cacheDurationMs = TimeUnit.MINUTES.toMillis(CACHE_DURATION_MINUTES)
        return cacheAge < cacheDurationMs
    }
    
    fun getCachedNews(context: Context, category: String): NewsArticle? {
        val prefs = getPrefs(context)
        val cachedData = prefs.getString("news_$category", null) ?: return null
        
        try {
            val cachedNews: CachedNews = gson.fromJson(cachedData, CachedNews::class.java)
            
            if (isCacheValid(cachedNews.timestamp)) {
                return cachedNews.news
            } else {
                // Cache expirado, remover
                prefs.edit().remove("news_$category").apply()
            }
        } catch (e: Exception) {
            // Erro ao deserializar, remover cache corrompido
            prefs.edit().remove("news_$category").apply()
        }
        
        return null
    }
    
    fun saveCachedNews(context: Context, category: String, news: NewsArticle) {
        val prefs = getPrefs(context)
        val cachedNews = CachedNews(news, System.currentTimeMillis())
        
        try {
            val json = gson.toJson(cachedNews)
            prefs.edit().putString("news_$category", json).apply()
        } catch (e: Exception) {
            // Erro ao serializar, não salvar cache
            e.printStackTrace()
        }
    }
    
    fun clearCache(context: Context) {
        val prefs = getPrefs(context)
        prefs.edit().clear().apply()
    }
    
    fun clearExpiredCache(context: Context) {
        val prefs = getPrefs(context)
        val allKeys = prefs.all.keys
        
        for (key in allKeys) {
            if (key.startsWith("news_")) {
                val cachedData = prefs.getString(key, null)
                if (cachedData != null) {
                    try {
                        val cachedNews: CachedNews = gson.fromJson(cachedData, CachedNews::class.java)
                        if (!isCacheValid(cachedNews.timestamp)) {
                            prefs.edit().remove(key).apply()
                        }
                    } catch (e: Exception) {
                        prefs.edit().remove(key).apply()
                    }
                }
            }
        }
    }
}
