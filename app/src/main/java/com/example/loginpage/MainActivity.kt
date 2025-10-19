package com.example.loginpage

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginpage.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.appCompatButton.setOnClickListener {
            val firstName = binding.etFirstName.text.toString().trim()
            val lastName = binding.etLastName.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()

            if (firstName.isEmpty()) {
                binding.tilFirstName.error = "First Name required"
                return@setOnClickListener
            } else {
                binding.tilFirstName.error = null
            }

            if (lastName.isEmpty()) {
                binding.tilLastName.error = "Last Name required"
                return@setOnClickListener
            } else {
                binding.tilLastName.error = null
            }

            if (phone.isEmpty()) {
                binding.tilPhone.error = "Phone required"
                return@setOnClickListener
            } else {
                binding.tilPhone.error = null
            }

            if (email.isEmpty()) {
                binding.tilEmail.error = "Email required"
                return@setOnClickListener
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.tilEmail.error = "Invalid email"
                return@setOnClickListener
            } else {
                binding.tilEmail.error = null
            }

            if (password.isEmpty()) {
                binding.tilPassword.error = "Password required"
                return@setOnClickListener
            } else {
                binding.tilPassword.error = null
            }

            if (confirmPassword.isEmpty()) {
                binding.tilConfirmPassword.error = "Confirm your password"
                return@setOnClickListener
            } else if (password != confirmPassword) {
                binding.tilConfirmPassword.error = "Passwords do not match"
                return@setOnClickListener
            } else {
                binding.tilConfirmPassword.error = null
            }


            Toast.makeText(this, "Sign up successful! Welcome, $firstName", Toast.LENGTH_LONG).show()


        }


        binding.textView16.setOnClickListener {
            startActivity(Intent(this, LogInPage::class.java))
        }
    }
}
