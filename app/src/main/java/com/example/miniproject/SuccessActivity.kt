package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.appcompat.app.AppCompatActivity
import com.example.miniproject.databinding.ActivitySuccessBinding
import java.util.*

class SuccessActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private lateinit var binding: ActivitySuccessBinding
    private var tts: TextToSpeech? = null
    private var messageToSpeak: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        messageToSpeak = intent.getStringExtra("msg") ?: "Payment is successfully done! Thank you for visiting Yum Pink Bites!"
        
        binding.tvSuccessHeader.text = "Yey! Ordered ✨"
        binding.tvSuccessMsg.text = messageToSpeak

        // Generate Receipt Data
        val items = CartManager.getReceiptItems()
        binding.tvReceiptItems.text = items
        binding.tvReceiptTotal.text = "₹${CartManager.getPreviousTotalPrice().toInt()}"

        tts = TextToSpeech(this, this)

        binding.btnGoHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.setLanguage(Locale.US)
            messageToSpeak?.let {
                tts?.speak(it, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}