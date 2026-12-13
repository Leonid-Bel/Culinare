package com.example.project

import android.content.Context
import kotlinx.coroutines.flow.Flow

object FavoritesRepository {
    private lateinit var dao: FavoriteDao

    fun init(context: Context) {
        val db = AppDatabase.getDatabase(context)
        dao = db.favoriteDao()
    }

    suspend fun add(dishName: String) {
        dao.addFavorite(FavoriteEntity(dishName))
    }

    suspend fun remove(dishName: String) {
        dao.removeFavorite(dishName)
    }

    fun getAll(): Flow<List<FavoriteEntity>> {
        return dao.getAllFavorites()
    }

    suspend fun isFavorite(dishName: String): Boolean {
        return dao.isFavorite(dishName)
    }
}