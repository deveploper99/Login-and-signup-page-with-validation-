package com.example.loginpage

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginpage.databinding.LogInPageBinding

class LogInPage : AppCompatActivity() {
    private lateinit var binding: LogInPageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = LogInPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val etEmail = binding.etEmail.text.toString()
            val etPassword = binding.etPassword.text.toString()

           if (etEmail.isEmpty()){
               Toast.makeText(this,"invalid input", Toast.LENGTH_LONG).show()
               return@setOnClickListener
           }

            if (etPassword.isEmpty()){
                Toast.makeText(this,"invalid input", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            if (etPassword.length<8){
                Toast.makeText(this,"invalid Input", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            Toast.makeText(this,"Login successfully", Toast.LENGTH_LONG).show()
        }


        binding.tvSignUp.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }


    }



}
