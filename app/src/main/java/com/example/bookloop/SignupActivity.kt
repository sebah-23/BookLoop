package com.example.bookloop

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bookloop.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCreateAccount.setOnClickListener {

            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword =
                binding.etConfirmPassword.text.toString()

            if (name.isEmpty()  ||email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                binding.etEmail.error = "Enter a valid email"

                return@setOnClickListener }

            if (password.length < 6) {

                binding.etPassword.error = "Password must be at least 6 characters"

                return@setOnClickListener
            }
            if (password != confirmPassword) {

                binding.etConfirmPassword.error = "Passwords do not match"

                return@setOnClickListener
            } else{
                Toast.makeText(this, "Account created successfully", Toast.LENGTH_SHORT).show()
            }

            val intent = Intent(this, LoginActivity::class.java)

            intent.putExtra("email", email)

            startActivity(intent)

            finish()
        }
    }
}