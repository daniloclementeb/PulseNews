package com.daniloclemente.pulsenews.presentation

import android.content.Context
import android.content.SharedPreferences

data class UserSettings(
    val selectedSource: String = "G1",
    val enabledCategories: Set<String> = setOf("geral") // Múltiplas categorias podem estar ativas
)

object SettingsManager {
    private const val PREFS_NAME = "pulse_news_settings"
    private const val KEY_SOURCE = "selected_source"
    private const val KEY_CATEGORIES = "enabled_categories"
    
    fun getSettings(context: Context): UserSettings {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val categoriesString = prefs.getString(KEY_CATEGORIES, "geral") ?: "geral"
        val categories = categoriesString.split(",").toSet()
        
        return UserSettings(
            selectedSource = prefs.getString(KEY_SOURCE, "G1") ?: "G1",
            enabledCategories = categories
        )
    }
    
    fun saveSettings(context: Context, settings: UserSettings) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_SOURCE, settings.selectedSource)
            .putString(KEY_CATEGORIES, settings.enabledCategories.joinToString(","))
            .apply()
    }
    
    fun saveSource(context: Context, source: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_SOURCE, source)
            .apply()
    }
    
    fun toggleCategory(context: Context, category: String, isEnabled: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val currentCategories = prefs.getString(KEY_CATEGORIES, "geral")?.split(",")?.toMutableSet() ?: mutableSetOf("geral")
        
        if (isEnabled) {
            currentCategories.add(category)
        } else {
            currentCategories.remove(category)
            // Garantir que pelo menos uma categoria esteja sempre ativa
            if (currentCategories.isEmpty()) {
                currentCategories.add("geral")
            }
        }
        
        prefs.edit()
            .putString(KEY_CATEGORIES, currentCategories.joinToString(","))
            .apply()
    }
}
