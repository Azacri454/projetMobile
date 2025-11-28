package com.example.myapplication.viewmodel

import android.app.Application
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.data.FavoriteEntity
import com.example.myapplication.model.Product
import com.example.myapplication.utils.UserSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).favoriteDao()
    
    // Déclencheur pour mise à jour dynamique
    private val _userIdTrigger = MutableStateFlow(UserSession.currentUserId)

    val favorites: Flow<List<FavoriteEntity>> = _userIdTrigger.flatMapLatest { userId ->
        if (userId != -1) {
            dao.getAllFavorites(userId)
        } else {
            flowOf(emptyList())
        }
    }

    // Pour vérifier si UN produit spécifique est favori
    fun isFavorite(id: Int): Flow<Boolean> = _userIdTrigger.flatMapLatest { userId ->
        if (userId != -1) {
            dao.isFavorite(userId, id)
        } else {
            flowOf(false)
        }
    }

    init {
        refreshSession()
    }

    fun refreshSession() {
        _userIdTrigger.value = UserSession.currentUserId
    }

    fun addFavorite(product: Product) {
        val userId = UserSession.currentUserId
        if (userId == -1) {
            Toast.makeText(getApplication(), "Please login first", Toast.LENGTH_SHORT).show()
            return
        }

        viewModelScope.launch {
             val entity = FavoriteEntity(
                userId = userId,
                id = product.id,
                title = product.title,
                price = product.price,
                image = product.image
            )
            dao.addFavorite(entity)
            refreshSession() // Mise à jour immédiate
        }
    }

    fun removeFavorite(productId: Int) {
        val userId = UserSession.currentUserId
        if (userId == -1) return

        viewModelScope.launch {
            dao.deleteById(userId, productId)
            refreshSession()
        }
    }
}
