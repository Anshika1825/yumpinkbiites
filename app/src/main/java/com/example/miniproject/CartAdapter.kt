package com.example.miniproject

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.databinding.ItemCartBinding

class CartAdapter(private val cartItems: List<FoodItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        holder.binding.tvCartFoodName.text = item.name
        holder.binding.tvCartFoodPrice.text = "₹${item.price.toInt()}"
        holder.binding.ivCartFoodImage.setImageResource(item.imageResId)
    }

    override fun getItemCount(): Int = cartItems.size
}