package com.example.miniproject

import java.io.Serializable

data class FoodItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int, // Local image resource
    val category: String,
    val rating: Float = 4.5f
) : Serializable