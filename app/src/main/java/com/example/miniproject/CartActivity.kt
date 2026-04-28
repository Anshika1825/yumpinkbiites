package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.miniproject.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCartList()

        binding.btnCheckout.setOnClickListener {
            if (CartManager.getItems().isNotEmpty()) {
                // Now we go to Address screen first
                startActivity(Intent(this, AddressActivity::class.java))
            } else {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupCartList() {
        binding.rvCart.layoutManager = LinearLayoutManager(this)
        binding.rvCart.adapter = CartAdapter(CartManager.getItems())
        binding.tvTotalPrice.text = "₹${CartManager.getTotalPrice().toInt()}"
    }
}