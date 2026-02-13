package com.example.myapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapp.data.Product
import com.example.myapp.data.RetrofitInstance
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    var products = mutableStateOf<List<Product>>(emptyList())
    var isLoading = mutableStateOf(false)
    var error = mutableStateOf("")

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            isLoading.value = true
            try {
                products.value = RetrofitInstance.api.getProducts()
            } catch (e: Exception) {
                error.value = "Erreur lors du chargement"
            } finally {
                isLoading.value = false
            }
        }
    }
}
