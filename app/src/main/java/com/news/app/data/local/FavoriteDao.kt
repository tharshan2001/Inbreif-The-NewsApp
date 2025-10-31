package com.news.app.data.local

import androidx.room.*
import com.news.app.data.model.NewsArticle

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(article: NewsArticle)

    @Query("SELECT * FROM favorites")
    suspend fun getAllFavorites(): List<NewsArticle>
}
