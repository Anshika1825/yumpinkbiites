package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.view.LayoutInflater
import android.view.View
import android.view.animation.Animation
import android.view.animation.TranslateAnimation
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.miniproject.databinding.ActivityScannerBinding
import com.google.android.material.button.MaterialButton
import java.util.*

class ScannerActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private lateinit var binding: ActivityScannerBinding
    private var tts: TextToSpeech? = null
    private var isProcessing = false
    private val CORRECT_PIN = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScannerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tts = TextToSpeech(this, this)
        
        // Start the aesthetic scanning line animation
        startScanningAnimation()

        binding.btnPayNow.setOnClickListener {
            if (!isProcessing) {
                simulateScanAndAskPin()
            }
        }
    }

    private fun startScanningAnimation() {
        val animation = TranslateAnimation(
            0f, 0f, 
            0f, 700f // Move from top to bottom
        )
        animation.duration = 2000
        animation.repeatCount = Animation.INFINITE
        animation.repeatMode = Animation.REVERSE
        binding.viewScannerLine.startAnimation(animation)
    }

    private fun simulateScanAndAskPin() {
        isProcessing = true
        binding.btnPayNow.isEnabled = false
        binding.progressBar.visibility = View.VISIBLE
        binding.tvStatus.visibility = View.VISIBLE
        binding.tvStatus.text = "Scanning QR Code... ✨"

        Handler(Looper.getMainLooper()).postDelayed({
            showPinDialog()
            // Reset processing state for UI
            isProcessing = false
            binding.btnPayNow.isEnabled = true
            binding.progressBar.visibility = View.GONE
            binding.tvStatus.visibility = View.GONE
        }, 2000)
    }

    private fun showPinDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.layout_pin_dialog, null)
        val dialog = AlertDialog.Builder(this, R.style.CustomAlertDialog)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        val etPin = dialogView.findViewById<EditText>(R.id.etUpiPin)
        val btnConfirm = dialogView.findViewById<MaterialButton>(R.id.btnConfirmPin)
        val btnCancel = dialogView.findViewById<MaterialButton>(R.id.btnCancelPin)

        btnConfirm.setOnClickListener {
            val enteredPin = etPin.text.toString()
            if (enteredPin == CORRECT_PIN) {
                dialog.dismiss()
                simulateFinalPayment()
            } else if (enteredPin.isEmpty()) {
                etPin.error = "Please enter PIN"
            } else {
                etPin.error = "Incorrect PIN! Try again."
                Toast.makeText(this, "Security Alert: Wrong PIN entered", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
            Toast.makeText(this, "Payment Cancelled", Toast.LENGTH_SHORT).show()
        }

        dialog.show()
    }

    private fun simulateFinalPayment() {
        isProcessing = true
        binding.btnPayNow.isEnabled = false
        binding.progressBar.visibility = View.VISIBLE
        binding.tvStatus.visibility = View.VISIBLE
        
        val handler = Handler(Looper.getMainLooper())
        binding.tvStatus.text = "PIN Verified. Authorizing... 🌸"
        
        handler.postDelayed({
            binding.tvStatus.text = "Processing with Bank... 🏦"
        }, 1500)

        handler.postDelayed({
            binding.tvStatus.text = "Securing Transaction... ✨"
        }, 3000)

        handler.postDelayed({
            completePayment()
        }, 4500)
    }

    private fun completePayment() {
        val successMsg = "Payment is successfully done! Thank you for visiting Yum Pink Bites!"
        speak(successMsg)
        
        // Add to Order History
        OrderManager.addOrder(CartManager.getReceiptItems(), CartManager.getTotalPrice())
        CartManager.clearCart()
        
        val intent = Intent(this, SuccessActivity::class.java)
        intent.putExtra("msg", successMsg)
        startActivity(intent)
        finish()
    }

    private fun speak(text: String) {
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.language = Locale.US
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}