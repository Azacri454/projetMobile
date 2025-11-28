package com.example.myapplication.model



data class Product(
    val id: Int,
    val title: String,
    val price: Int,
    val image: Int?,       // Nullable : permet d’illustrer l’usage
    val tag: String? = null,
    val description: String? = null
)
