package com.pichu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            if (validateLogin()) {
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun validateLogin(): Boolean {
        val username = etUsername.text.toString()
        val password = etPassword.text.toString()

        return when {
            username.isEmpty() || password.isEmpty() -> {
                Toast.makeText(this, "Будь ласка, заповніть усі поля", Toast.LENGTH_SHORT).show()
                false
            }
            password.length < 6 -> {
                Toast.makeText(this, "Пароль має містити мінімум 6 символів", Toast.LENGTH_SHORT).show()
                false
            }
            else -> {
                Toast.makeText(this, "Вхід успішний! Ласкаво просимо, $username!", Toast.LENGTH_SHORT).show()
                true
            }
        }
    }
}

