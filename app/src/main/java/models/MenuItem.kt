package com.example.ramenapp.models

import java.io.Serializable

data class MenuItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val spiceLevel: Int = 0,
    val imageResId: Int = 0  // This is already part of the data class
) : Serializable