package com.example.miniproject

object CartManager {
    private val cartItems = mutableListOf<FoodItem>()
    private var lastTotalPrice = 0.0
    private var lastReceiptItems = ""

    fun addItem(item: FoodItem) {
        cartItems.add(item)
    }

    fun getItems(): List<FoodItem> = cartItems

    fun getTotalPrice(): Double {
        return cartItems.sumOf { it.price }
    }

    fun clearCart() {
        // Save data for receipt before clearing
        lastTotalPrice = getTotalPrice()
        lastReceiptItems = cartItems.joinToString("\n") { "${it.name} - ₹${it.price.toInt()}" }
        cartItems.clear()
    }

    fun getPreviousTotalPrice(): Double = lastTotalPrice
    
    fun getReceiptItems(): String = lastReceiptItems
}