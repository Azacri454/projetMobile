package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Product
import com.example.myapplication.network.RetrofitInstance
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products
    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                // On lance les 3 appels en parallèle pour gagner du temps
                val beautyDeferred = async { RetrofitInstance.api.getBeautyProducts() }
                val fragranceDeferred = async { RetrofitInstance.api.getFragrances() }
                val skinCareDeferred = async { RetrofitInstance.api.getSkinCare() }

                // On attend que les 3 aient fini
                val responses = awaitAll(beautyDeferred, fragranceDeferred, skinCareDeferred)

                // On fusionne toutes les listes en une seule
                val allProducts = responses.flatMap { it.products }
                
                // On mélange la liste pour que ce soit plus joli (mixte)
                _products.value = allProducts.shuffled()
                
            } catch (e: Exception) {
                _error.value = "Failed to load products: ${e.message}"
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
    
    fun getProductById(id: Int): Product? {
        return _products.value.find { it.id == id }
    }
}
