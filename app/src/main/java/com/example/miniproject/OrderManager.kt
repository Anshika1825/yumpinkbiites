package com.example.miniproject

data class Order(val id: String, val date: String, val items: String, val total: Double)

object OrderManager {
    private val orders = mutableListOf<Order>()

    fun addOrder(items: String, total: Double) {
        val id = "#YPB${(1000..9999).random()}"
        val date = java.text.SimpleDateFormat("dd MMM yyyy, HH:mm", java.util.Locale.getDefault()).format(java.util.Date())
        orders.add(0, Order(id, date, items, total))
    }

    fun getOrders(): List<Order> = orders
}