package com.example.ramenapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ramenapp.MainActivity
import com.example.ramenapp.R
import com.example.ramenapp.adapters.MenuAdapter
import com.example.ramenapp.repository.MenuRepository
import com.example.ramenapp.utils.CartManager
import com.google.android.material.badge.BadgeDrawable
import com.google.android.material.badge.BadgeUtils

class MenuFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var menuAdapter: MenuAdapter
    private lateinit var cartButton: ImageButton
    private lateinit var cartBadge: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.menuRecyclerView)
        cartButton = view.findViewById(R.id.cartButton)
        cartBadge = view.findViewById(R.id.cartBadge)

        setupRecyclerView()
        updateCartBadge()

        cartButton.setOnClickListener {
            (activity as? MainActivity)?.loadFragment(CartFragment())
        }
    }

    private fun setupRecyclerView() {
        menuAdapter = MenuAdapter(MenuRepository.getAllItems()) { menuItem ->
            CartManager.addItem(menuItem)
            updateCartBadge()
        }

        recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = menuAdapter
        }
    }

    private fun updateCartBadge() {
        val count = CartManager.getItemCount()
        if (count > 0) {
            cartBadge.visibility = View.VISIBLE
            cartBadge.text = count.toString()
        } else {
            cartBadge.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }
}