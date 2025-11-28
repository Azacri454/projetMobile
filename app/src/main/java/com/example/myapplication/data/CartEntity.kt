package com.example.myapplication.data

import androidx.room.Entity

@Entity(tableName = "cart_table", primaryKeys = ["userId", "id"])
data class CartEntity(
    val userId: Int, // L'utilisateur à qui appartient ce panier
    val id: Int,     // ID du produit
    val title: String,
    val price: Double,
    val image: String,
    val quantity: Int
)
