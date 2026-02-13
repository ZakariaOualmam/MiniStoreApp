
package com.example.myapp.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapp.data.Product

data class CartItem(val product: Product, val quantity: Int)

class CartViewModel : ViewModel() {
    private val _cartItems: MutableState<List<CartItem>> = mutableStateOf(emptyList())
    val cartItems: MutableState<List<CartItem>> get() = _cartItems

    fun add(product: Product) {
        val index = _cartItems.value.indexOfFirst { it.product.id == product.id }
        _cartItems.value = if (index != -1) {
            _cartItems.value.mapIndexed { i, item ->
                if (i == index) item.copy(quantity = item.quantity + 1) else item
            }
        } else {
            _cartItems.value + CartItem(product, 1)
        }
    }

    fun getTotalPrice(): Double = _cartItems.value.sumOf { it.product.price * it.quantity }
    fun getTotalProductCount(): Int = _cartItems.value.sumOf { it.quantity }
}
