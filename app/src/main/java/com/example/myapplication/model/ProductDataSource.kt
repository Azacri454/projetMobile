package com.example.myapplication.model

import com.example.myapplication.R

// DEPRECATED: This data source is replaced by API + Room.
// Keeping it momentarily to avoid compilation errors in unused files if any.
object ProductDataSource {
    val products = emptyList<Product>()
    
    fun getProductById(id: Int): Product? {
        return null
    }
}
