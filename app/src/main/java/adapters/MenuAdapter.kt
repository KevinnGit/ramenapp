package com.example.ramenapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ramenapp.R
import com.example.ramenapp.models.MenuItem

class MenuAdapter(
    private val items: List<MenuItem>,
    private val onAddClick: (MenuItem) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_HEADER = 0
        const val TYPE_ITEM = 1
    }

    private val displayItems = mutableListOf<Any>()

    init {
        // Group items by category
        val categories = items.groupBy { it.category }
        categories.forEach { (category, categoryItems) ->
            displayItems.add(category) // Add category header
            displayItems.addAll(categoryItems) // Add items
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (displayItems[position] is String) TYPE_HEADER else TYPE_ITEM
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_HEADER) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_category_header, parent, false)
            HeaderViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_menu, parent, false)
            MenuViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is HeaderViewHolder -> {
                val category = displayItems[position] as String
                holder.bind(category)
            }
            is MenuViewHolder -> {
                val item = displayItems[position] as MenuItem
                holder.bind(item, onAddClick)
            }
        }
    }

    override fun getItemCount(): Int = displayItems.size

    // Header ViewHolder
    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val categoryTitle: TextView = view.findViewById(R.id.categoryTitle)

        fun bind(category: String) {
            categoryTitle.text = when (category) {
                "Ramen" -> "RAMEN SECTION"
                "Donburi" -> "DONBURI SECTION"
                "Others" -> "OTHER SECTION"
                else -> category.uppercase()
            }
        }
    }

    // Menu Item ViewHolder
    class MenuViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val imageView: ImageView = view.findViewById(R.id.itemImage)
        private val nameText: TextView = view.findViewById(R.id.itemName)
        private val descriptionText: TextView = view.findViewById(R.id.itemDescription)
        private val priceText: TextView = view.findViewById(R.id.itemPrice)
        private val spiceText: TextView = view.findViewById(R.id.itemSpice)
        private val addButton: Button = view.findViewById(R.id.addButton)

        fun bind(item: MenuItem, onAddClick: (MenuItem) -> Unit) {
            if (item.imageResId != 0) {
                imageView.setImageResource(item.imageResId)
            }

            nameText.text = item.name
            descriptionText.text = item.description
            priceText.text = "₱${String.format("%.2f", item.price)}"

            if (item.spiceLevel > 0) {
                spiceText.visibility = View.VISIBLE
                spiceText.text = "🌶️".repeat(item.spiceLevel)
            } else {
                spiceText.visibility = View.GONE
            }

            addButton.setOnClickListener {
                onAddClick(item)
            }
        }
    }
}