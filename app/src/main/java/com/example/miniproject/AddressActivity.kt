package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.miniproject.databinding.ActivityAddressBinding

class AddressActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddressBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnProceedToPay.setOnClickListener {
            val name = binding.etFullName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val house = binding.etHouseNo.text.toString().trim()
            val area = binding.etArea.text.toString().trim()
            val pincode = binding.etPincode.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || house.isEmpty() || area.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if (phone.length < 10) {
                Toast.makeText(this, "Please enter a valid phone number", Toast.LENGTH_SHORT).show()
            } else if (pincode.length < 6) {
                Toast.makeText(this, "Please enter a valid pincode", Toast.LENGTH_SHORT).show()
            } else {
                // All fields are valid, proceed to Scanner for payment
                startActivity(Intent(this, ScannerActivity::class.java))
                finish()
            }
        }
    }
}