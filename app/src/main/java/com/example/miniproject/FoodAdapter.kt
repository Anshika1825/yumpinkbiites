package com.example.miniproject

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.databinding.ItemFoodBinding

class FoodAdapter(private var foodList: List<FoodItem>) :
    RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    class FoodViewHolder(val binding: ItemFoodBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val item = foodList[position]
        holder.binding.tvFoodName.text = item.name
        holder.binding.tvFoodPrice.text = "₹${item.price.toInt()}"
        holder.binding.tvRating.text = "⭐ ${item.rating}"
        holder.binding.ivFoodImage.setImageResource(item.imageResId)

        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, DetailsActivity::class.java)
            intent.putExtra("foodItem", item)
            it.context.startActivity(intent)
        }

        holder.binding.btnAdd.setOnClickListener {
            CartManager.addItem(item)
            Toast.makeText(it.context, "${item.name} added to cart", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = foodList.size

    fun updateList(newList: List<FoodItem>) {
        foodList = newList
        notifyDataSetChanged()
    }
}