package com.example.game

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val player1Input = findViewById<EditText>(R.id.et_player1)
        val player2Input = findViewById<EditText>(R.id.et_player2)
        val startBtn = findViewById<Button>(R.id.btn_start)

        startBtn.setOnClickListener {

            val name1 = player1Input.text.toString().trim()
            val name2 = player2Input.text.toString().trim()

            // Validation
            if (name1.isEmpty()) {
                player1Input.error = "Enter Player 1 name"
                player1Input.requestFocus()
                return@setOnClickListener
            }

            if (name2.isEmpty()) {
                player2Input.error = "Enter Player 2 name"
                player2Input.requestFocus()
                return@setOnClickListener
            }

            if (name1.equals(name2, ignoreCase = true)) {
                Toast.makeText(this, "Names must be different", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Intent to MainActivity
            val intent = Intent(this, MainActivity::class.java).apply {
                putExtra("P1", name1)
                putExtra("P2", name2)
            }

            startActivity(intent)
            finish() // 🔥 prevents going back to login
        }
    }
}