package com.example.myapplication.viewmodel

import android.app.Application
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.data.CartEntity
import com.example.myapplication.model.Product
import com.example.myapplication.utils.NotificationHelper
import com.example.myapplication.utils.UserSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).cartDao()
    
    // Astuce : On utilise un StateFlow pour déclencher la mise à jour quand l'utilisateur change
    private val _userIdTrigger = MutableStateFlow(UserSession.currentUserId)
    
    val cartItems: Flow<List<CartEntity>> = _userIdTrigger.flatMapLatest { userId ->
        if (userId != -1) {
            dao.getAllCartItems(userId)
        } else {
            flowOf(emptyList())
        }
    }

    init {
        NotificationHelper.createNotificationChannel(application)
        refreshSession()
    }

    // Appeler cette méthode quand on arrive sur l'écran
    fun refreshSession() {
        _userIdTrigger.value = UserSession.currentUserId
    }

    fun addToCart(product: Product, quantity: Int = 1) {
        val userId = UserSession.currentUserId
        if (userId == -1) {
            Toast.makeText(getApplication(), "Please login first", Toast.LENGTH_SHORT).show()
            return
        }

        viewModelScope.launch {
            val existingItem = dao.getCartItemById(userId, product.id)

            if (existingItem != null) {
                dao.updateQuantity(userId, existingItem.id, existingItem.quantity + quantity)
            } else {
                val entity = CartEntity(
                    userId = userId,
                    id = product.id,
                    title = product.title,
                    price = product.price,
                    image = product.image,
                    quantity = quantity
                )
                dao.addToCart(entity)
            }
            
            Toast.makeText(getApplication(), "Added $quantity to cart!", Toast.LENGTH_SHORT).show()
            NotificationHelper.showAddToCartNotification(getApplication(), product.title)
            
            // S'assurer que la vue est à jour
            refreshSession()
        }
    }

    fun removeFromCart(item: CartEntity) {
        viewModelScope.launch {
            dao.removeFromCart(item)
        }
    }

    fun clearCart() {
        val userId = UserSession.currentUserId
        if (userId == -1) return

        viewModelScope.launch {
            dao.clearCart(userId)
        }
    }
}
