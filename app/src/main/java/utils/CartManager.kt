package com.example.ramenapp.utils

import com.example.ramenapp.models.CartItem
import com.example.ramenapp.models.MenuItem

object CartManager {
    private val cartItems = mutableListOf<CartItem>()

    fun getCartItems(): List<CartItem> = cartItems

    fun addItem(menuItem: MenuItem) {
        val existingItem = cartItems.find { it.menuItem.id == menuItem.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(menuItem, 1))
        }
    }

    fun updateQuantity(cartItem: CartItem, newQuantity: Int) {
        if (newQuantity <= 0) {
            cartItems.remove(cartItem)
        } else {
            cartItem.quantity = newQuantity
        }
    }

    fun getItemCount(): Int = cartItems.sumOf { it.quantity }

    fun getSubtotal(): Double = cartItems.sumOf { it.totalPrice }

    fun getTax(): Double = getSubtotal() * 0.08

    fun getTotal(): Double = getSubtotal() + getTax()

    fun clearCart() {
        cartItems.clear()
    }
}