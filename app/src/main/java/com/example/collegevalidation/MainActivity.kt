package com.example.collegevalidation

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // 1) Check empty fields
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Both fields must be filled", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2) College Email Validation (change domain as needed)
            val emailPattern = "^[A-Za-z0-9._%+-]+@yourcollege\\.edu$"
            if (!email.matches(Regex(emailPattern))) {
                Toast.makeText(this, "Enter valid college email ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3) Password Validation
            // At least 12 chars, 1 uppercase, 1 digit, 1 special char
            val passwordPattern = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#\$%^&+=!]).{12,}$"
            if (!password.matches(Regex(passwordPattern))) {
                Toast.makeText(
                    this,
                    "Password must be 12 chars with 1 uppercase, 1 number & 1 special symbol",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // If all conditions pass
            Toast.makeText(this, "Email and Password are valid", Toast.LENGTH_SHORT).show()
        }
    }
}