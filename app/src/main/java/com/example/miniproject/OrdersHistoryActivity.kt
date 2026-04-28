package com.example.miniproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.databinding.ActivityOrdersHistoryBinding
import com.example.miniproject.databinding.ItemOrderBinding

class OrdersHistoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrdersHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrdersHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarOrders.setNavigationOnClickListener { finish() }

        binding.rvOrders.layoutManager = LinearLayoutManager(this)
        binding.rvOrders.adapter = OrderAdapter(OrderManager.getOrders())
    }

    class OrderAdapter(private val orders: List<Order>) : RecyclerView.Adapter<OrderAdapter.ViewHolder>() {
        class ViewHolder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return ViewHolder(binding)
        }
        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val order = orders[position]
            holder.binding.tvOrderId.text = order.id
            holder.binding.tvOrderDate.text = order.date
            holder.binding.tvOrderItems.text = order.items
            holder.binding.tvOrderTotal.text = "₹${order.total.toInt()}"
        }
        override fun getItemCount() = orders.size
    }
}