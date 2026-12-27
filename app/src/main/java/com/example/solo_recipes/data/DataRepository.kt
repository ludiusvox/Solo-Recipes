package com.example.solo_recipes.data

import android.content.Context
import com.example.solo_recipes.model.FlavorComponent
import com.example.solo_recipes.model.Recipe
import com.example.solo_recipes.util.ShoppingDates
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class DataRepository(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = true }
    private val pantryFile = File(context.filesDir, "pantry_v2.json")
    private val recipesFile = File(context.filesDir, "recipes_v2.json")
    private val settingsFile = File(context.filesDir, "settings.json")
    private val shoppingFile = File(context.filesDir, "shopping_list.json")

    fun savePantry(items: List<FlavorComponent>) {
        pantryFile.writeText(json.encodeToString(items))
    }

    fun loadPantry(defaults: List<FlavorComponent>): List<FlavorComponent> {
        return if (pantryFile.exists()) {
            try {
                json.decodeFromString(pantryFile.readText())
            } catch (e: Exception) {
                defaults
            }
        } else {
            defaults
        }
    }

    fun saveRecipes(recipes: List<Recipe>) {
        recipesFile.writeText(json.encodeToString(recipes))
    }

    fun loadRecipes(defaults: List<Recipe>): List<Recipe> {
        return if (recipesFile.exists()) {
            try {
                json.decodeFromString(recipesFile.readText())
            } catch (e: Exception) {
                defaults
            }
        } else {
            defaults
        }
    }
    
    fun saveUnitSystem(system: String) {
        settingsFile.writeText(system)
    }
    
    fun loadUnitSystem(): String {
        return if (settingsFile.exists()) settingsFile.readText() else "English"
    }

    fun saveShoppingList(list: Map<String, List<String>>) {
        // Keep only the newest MAX_SAVED_DATES dated lists; older dates are
        // dropped on every write so the history cannot grow past the cap.
        val trimmed = ShoppingDates.trimToNewest(list.keys)
            .associateWith { list.getValue(it) }
        shoppingFile.writeText(json.encodeToString(trimmed))
    }

    fun loadShoppingList(): Map<String, List<String>> {
        if (!shoppingFile.exists()) return emptyMap()
        return try {
            val loaded = json.decodeFromString<Map<String, List<String>>>(shoppingFile.readText())
            // Trim on read too, so lists saved by an older build (or copied
            // in by hand) come up already limited to the retained history.
            ShoppingDates.trimToNewest(loaded.keys)
                .associateWith { loaded.getValue(it) }
        } catch (e: Exception) {
            emptyMap()
        }
    }

    fun clearAll() {
        pantryFile.delete()
        recipesFile.delete()
        settingsFile.delete()
        shoppingFile.delete()
        val imageDir = File(context.filesDir, "images")
        if (imageDir.exists()) {
            imageDir.deleteRecursively()
        }
    }
}
