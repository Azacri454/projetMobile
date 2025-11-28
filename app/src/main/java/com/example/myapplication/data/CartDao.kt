package com.example.myapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_table WHERE userId = :userId")
    fun getAllCartItems(userId: Int): Flow<List<CartEntity>>

    @Query("SELECT * FROM cart_table WHERE userId = :userId AND id = :productId LIMIT 1")
    suspend fun getCartItemById(userId: Int, productId: Int): CartEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(item: CartEntity)

    @Query("UPDATE cart_table SET quantity = :quantity WHERE userId = :userId AND id = :productId")
    suspend fun updateQuantity(userId: Int, productId: Int, quantity: Int)

    @Delete
    suspend fun removeFromCart(item: CartEntity)

    @Query("DELETE FROM cart_table WHERE userId = :userId")
    suspend fun clearCart(userId: Int)
}
