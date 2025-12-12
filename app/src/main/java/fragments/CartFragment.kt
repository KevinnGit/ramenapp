package com.example.ramenapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ramenapp.MainActivity
import com.example.ramenapp.R
import com.example.ramenapp.adapters.CartAdapter
import com.example.ramenapp.utils.CartManager

class CartFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private lateinit var emptyView: View
    private lateinit var summaryView: View
    private lateinit var subtotalText: TextView
    private lateinit var taxText: TextView
    private lateinit var totalText: TextView
    private lateinit var continueButton: Button
    private lateinit var checkoutButton: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.cartRecyclerView)
        emptyView = view.findViewById(R.id.emptyCartView)
        summaryView = view.findViewById(R.id.cartSummary)
        subtotalText = view.findViewById(R.id.subtotalText)
        taxText = view.findViewById(R.id.taxText)
        totalText = view.findViewById(R.id.totalText)
        continueButton = view.findViewById(R.id.continueShoppingButton)
        checkoutButton = view.findViewById(R.id.checkoutButton)

        setupRecyclerView()
        updateUI()

        continueButton.setOnClickListener {
            (activity as? MainActivity)?.loadFragment(MenuFragment())
        }

        checkoutButton.setOnClickListener {
            (activity as? MainActivity)?.loadFragment(CheckoutFragment())
        }

        view.findViewById<Button>(R.id.browseMenuButton).setOnClickListener {
            (activity as? MainActivity)?.loadFragment(MenuFragment())
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(CartManager.getCartItems()) { cartItem, newQuantity ->
            CartManager.updateQuantity(cartItem, newQuantity)
            updateUI()
        }

        recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cartAdapter
        }
    }

    private fun updateUI() {
        val items = CartManager.getCartItems()

        if (items.isEmpty()) {
            recyclerView.visibility = View.GONE
            summaryView.visibility = View.GONE
            emptyView.visibility = View.VISIBLE
        } else {
            recyclerView.visibility = View.VISIBLE
            summaryView.visibility = View.VISIBLE
            emptyView.visibility = View.GONE

            cartAdapter.notifyDataSetChanged()

            subtotalText.text = "$${String.format("%.2f", CartManager.getSubtotal())}"
            taxText.text = "$${String.format("%.2f", CartManager.getTax())}"
            totalText.text = "$${String.format("%.2f", CartManager.getTotal())}"
        }
    }
}