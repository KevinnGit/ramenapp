package com.example.ramenapp.models

import java.io.Serializable

data class CartItem(
    val menuItem: MenuItem,
    var quantity: Int = 1
) : Serializable {
    val totalPrice: Double
        get() = menuItem.price * quantity
}