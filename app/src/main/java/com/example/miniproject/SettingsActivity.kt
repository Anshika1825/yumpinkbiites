package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.miniproject.databinding.ActivitySettingsBinding
import com.google.android.material.button.MaterialButton

class SettingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbarSettings.setNavigationOnClickListener { finish() }

        // Change Password
        binding.tvChangePassword.setOnClickListener {
            showChangePasswordDialog()
        }

        // Privacy Policy
        binding.tvPrivacyPolicy.setOnClickListener {
            showPrivacyPolicy()
        }

        // Delete Account
        binding.tvDeleteAccount.setOnClickListener {
            showDeleteAccountDialog()
        }

        // Pink Aesthetic Mode Toggle
        binding.switchDarkMode.isChecked = UserManager.isAestheticMode
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            UserManager.isAestheticMode = isChecked
            applyAestheticMode(isChecked)
            Toast.makeText(this, if (isChecked) "Aesthetic Mode On ✨" else "Normal Mode On", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showChangePasswordDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.layout_change_password, null)
        val dialog = AlertDialog.Builder(this, R.style.CustomAlertDialog)
            .setView(dialogView)
            .create()

        val etOld = dialogView.findViewById<EditText>(R.id.etOldPassword)
        val etNew = dialogView.findViewById<EditText>(R.id.etNewPassword)
        val btnUpdate = dialogView.findViewById<MaterialButton>(R.id.btnUpdatePassword)

        btnUpdate.setOnClickListener {
            val oldPass = etOld.text.toString()
            val newPass = etNew.text.toString()

            if (oldPass == UserManager.userPass) {
                if (newPass.isNotEmpty()) {
                    UserManager.userPass = newPass
                    Toast.makeText(this, "Password Updated Successfully!", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                } else {
                    etNew.error = "Enter new password"
                }
            } else {
                etOld.error = "Incorrect old password"
            }
        }
        dialog.show()
    }

    private fun showDeleteAccountDialog() {
        AlertDialog.Builder(this)
            .setTitle("Delete Account")
            .setMessage("Are you sure you want to delete your account? This action cannot be undone.")
            .setPositiveButton("Delete") { _, _ ->
                UserManager.userEmail = null
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
                Toast.makeText(this, "Account Deleted Successfully", Toast.LENGTH_LONG).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showPrivacyPolicy() {
        val policy = """
            Yum Pink Bites Privacy Policy
            
            1. Data Collection: We collect your email and name to provide a personalized experience.
            2. Security: Your data is stored locally and securely within the app.
            3. Cookies: We use local cache to store your favorite pink treats.
            4. Third Parties: We do not share your data with anyone.
            
            Thank you for trusting Yum Pink Bites! 🌸
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Privacy Policy")
            .setMessage(policy)
            .setPositiveButton("I Understand", null)
            .show()
    }

    private fun applyAestheticMode(enabled: Boolean) {
        if (enabled) {
            binding.settingsRoot.setBackgroundResource(R.drawable.main_gradient_bg)
        } else {
            binding.settingsRoot.setBackgroundColor(android.graphics.Color.WHITE)
        }
    }
}