package com.example.ramenapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.ramenapp.MainActivity
import com.example.ramenapp.R
import com.example.ramenapp.utils.CartManager
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class CheckoutFragment : Fragment() {

    private lateinit var nameInput: EditText
    private lateinit var phoneInput: EditText
    private lateinit var pickupTimeGroup: ChipGroup
    private lateinit var instructionsInput: EditText
    private lateinit var orderSummaryText: TextView
    private lateinit var orderTotalText: TextView
    private lateinit var placeOrderButton: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_checkout, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        nameInput = view.findViewById(R.id.nameInput)
        phoneInput = view.findViewById(R.id.phoneInput)
        pickupTimeGroup = view.findViewById(R.id.pickupTimeGroup)
        instructionsInput = view.findViewById(R.id.instructionsInput)
        orderSummaryText = view.findViewById(R.id.orderSummaryText)
        orderTotalText = view.findViewById(R.id.orderTotalText)
        placeOrderButton = view.findViewById(R.id.placeOrderButton)

        updateOrderSummary()

        placeOrderButton.setOnClickListener {
            if (validateForm()) {
                placeOrder()
            }
        }
    }

    private fun validateForm(): Boolean {
        if (nameInput.text.isBlank()) {
            nameInput.error = "Name is required"
            return false
        }

        if (phoneInput.text.isBlank()) {
            phoneInput.error = "Phone number is required"
            return false
        }

        return true
    }

    private fun placeOrder() {
        Toast.makeText(requireContext(), "Order placed successfully!", Toast.LENGTH_LONG).show()
        CartManager.clearCart()
        (activity as? MainActivity)?.loadFragment(MenuFragment())
    }

    private fun updateOrderSummary() {
        val items = CartManager.getCartItems()
        val summary = StringBuilder()

        items.forEach { cartItem ->
            summary.append("${cartItem.quantity}x ${cartItem.menuItem.name} - ")
            summary.append("$${String.format("%.2f", cartItem.totalPrice)}\n")
        }

        orderSummaryText.text = summary.toString()
        orderTotalText.text = "$${String.format("%.2f", CartManager.getTotal())}"
    }
}
