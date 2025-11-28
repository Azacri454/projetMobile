package com.example.myapplication.model

// DEPRECATED: This state is replaced by CartViewModel + Room.
// Keeping it momentarily to avoid compilation errors in unused files if any.

object CartState {
    // No-op implementation
    val cartItems = emptyList<Product>()

    fun addToCart(product: Product) {}

    fun removeFromCart(product: Product) {}
    
    fun clearCart() {}

    fun getTotalPrice(): Int {
        return 0
    }
}
