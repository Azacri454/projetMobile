package com.example.myapplication.data

import androidx.room.Entity

@Entity(tableName = "favorites", primaryKeys = ["userId", "id"])
data class FavoriteEntity(
    val userId: Int, // L'utilisateur à qui appartient ce favori
    val id: Int,     // ID du produit
    val title: String,
    val price: Double,
    val image: String
)
