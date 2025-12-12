package com.example.ramenapp.repository

import com.example.ramenapp.R
import com.example.ramenapp.models.MenuItem

object MenuRepository {
    fun getAllItems(): List<MenuItem> = listOf(
        // RAMEN SECTION
        MenuItem(1, "Shoyu Ramen", "Soy sauce broth with chashu", 349.00, "Ramen", 0, R.drawable.shoyu_ramen),
        MenuItem(2, "Miso Ramen", "Hearty miso broth with corn", 369.00, "Ramen", 1, R.drawable.miso_ramen),
        MenuItem(3, "Tonkotsu Ramen", "Rich pork bone broth", 399.00, "Ramen", 0, R.drawable.tonkotsu_ramen),
        MenuItem(4, "Shio Ramen", "Salt-based clear broth", 319.00, "Ramen", 0, R.drawable.shio_ramen),
        MenuItem(5, "Kitakata Ramen", "Flat noodles with soy broth", 309.00, "Ramen", 0, R.drawable.kitakata_ramen),

        // DONBURI SECTION
        MenuItem(6, "Katsudon", "Breaded pork cutlet on rice", 279.00, "Donburi", 0, R.drawable.katsudon),
        MenuItem(7, "Gyudon", "Beef bowl", 289.00, "Donburi", 0, R.drawable.gyudon),
        MenuItem(8, "Unadon", "Grilled eel on rice", 249.00, "Donburi", 0, R.drawable.unadon),
        MenuItem(9, "Hokkaidon", "Seafood rice bowl", 289.00, "Donburi", 0, R.drawable.hokkaidon),

        // OTHER SECTION
        MenuItem(10, "Pork Gyoza", "Pan-fried dumplings", 149.00, "Others", 0, R.drawable.pork_gyoza),
        MenuItem(11, "Karaage", "Japanese fried chicken", 129.00, "Others", 0, R.drawable.karaage),
        MenuItem(12, "Tempura", "Battered shrimp and vegetables", 99.00, "Others", 0, R.drawable.tempura)

    )

    fun getItemsByCategory(category: String): List<MenuItem> {
        return getAllItems().filter { it.category == category }
    }

    fun getCategories(): List<String> {
        return listOf("Ramen", "Donburi", "Others")
    }
}