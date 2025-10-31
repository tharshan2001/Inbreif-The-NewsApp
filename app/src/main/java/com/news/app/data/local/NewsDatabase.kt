package com.news.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.news.app.data.model.NewsArticle
import com.news.app.data.model.User

@Database(entities = [User::class, NewsArticle::class], version = 1)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun favoriteDao(): FavoriteDao
}
