package com.example.miniproject

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.miniproject.databinding.ActivityDetailsBinding

class DetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val foodItem = intent.getSerializableExtra("foodItem") as? FoodItem

        foodItem?.let { item ->
            binding.tvDetailName.text = item.name
            binding.tvDetailPrice.text = "₹${item.price.toInt()}"
            binding.tvDetailDesc.text = item.description
            binding.ivFoodLarge.setImageResource(item.imageResId)
            binding.tvDetailRating.text = "⭐ ${item.rating} (50+ Reviews)"

            binding.btnAddToCart.setOnClickListener {
                CartManager.addItem(item)
                Toast.makeText(this, "${item.name} added to cart", Toast.LENGTH_SHORT).show()
            }
        }

        binding.ivBack.setOnClickListener {
            finish()
        }
    }
}