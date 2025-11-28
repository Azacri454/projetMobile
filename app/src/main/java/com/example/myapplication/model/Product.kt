package com.example.myapplication.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    
    // L'API DummyJSON appelle l'image "thumbnail" ou "images"
    // On mappe "thumbnail" vers notre variable "image"
    @SerializedName("thumbnail")
    val image: String,
    
    val category: String? = null,
    val description: String? = null
)

// Cette classe sert juste à récupérer la liste car DummyJSON renvoie { "products": [...] }
data class ProductResponse(
    val products: List<Product>
)
