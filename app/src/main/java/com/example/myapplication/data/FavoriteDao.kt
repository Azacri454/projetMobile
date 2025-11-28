package com.example.myapplication.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites WHERE userId = :userId")
    fun getAllFavorites(userId: Int): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE userId = :userId AND id = :productId)")
    fun isFavorite(userId: Int, productId: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(item: FavoriteEntity)

    @Delete
    suspend fun removeFavorite(item: FavoriteEntity)
    
    @Query("DELETE FROM favorites WHERE userId = :userId AND id = :productId")
    suspend fun deleteById(userId: Int, productId: Int)
}
