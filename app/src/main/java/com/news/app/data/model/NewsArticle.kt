package com.news.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class NewsArticle(
    @PrimaryKey(autoGenerate = true) val localId: Int = 0,
    val title: String,
    val author: String?,
    val description: String?,
    val urlToImage: String?,
    val publishedAt: String
)
