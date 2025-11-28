package com.example.myapplication.model

import androidx.compose.runtime.mutableStateListOf

object CartState {
    private val _cartItems = mutableStateListOf<Product>()
    val cartItems: List<Product> get() = _cartItems

    fun addToCart(product: Product) {
        _cartItems.add(product)
    }

    fun removeFromCart(product: Product) {
        _cartItems.remove(product)
    }
    
    fun clearCart() {
        _cartItems.clear()
    }

    fun getTotalPrice(): Int {
        return _cartItems.sumOf { it.price }
    }
}
