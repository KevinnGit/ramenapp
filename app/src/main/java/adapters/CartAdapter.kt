package com.example.ramenapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ramenapp.R
import com.example.ramenapp.models.CartItem

class CartAdapter(
    private val items: List<CartItem>,
    private val onQuantityChange: (CartItem, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText: TextView = view.findViewById(R.id.cartItemName)
        val priceText: TextView = view.findViewById(R.id.cartItemPrice)
        val quantityText: TextView = view.findViewById(R.id.quantityText)
        val totalText: TextView = view.findViewById(R.id.cartItemTotal)
        val decreaseButton: ImageButton = view.findViewById(R.id.decreaseButton)
        val increaseButton: ImageButton = view.findViewById(R.id.increaseButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = items[position]

        holder.nameText.text = cartItem.menuItem.name
        holder.priceText.text = "$${String.format("%.2f", cartItem.menuItem.price)} each"
        holder.quantityText.text = cartItem.quantity.toString()
        holder.totalText.text = "$${String.format("%.2f", cartItem.totalPrice)}"

        holder.decreaseButton.setOnClickListener {
            onQuantityChange(cartItem, cartItem.quantity - 1)
        }

        holder.increaseButton.setOnClickListener {
            onQuantityChange(cartItem, cartItem.quantity + 1)
        }
    }

    override fun getItemCount(): Int = items.size
}