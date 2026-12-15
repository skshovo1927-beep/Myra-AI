package com.myra.ai

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val apiKey = "AQ.Ab8RN6...IDoUIkbJu8mmUtjYtpVnkU4wNpB6PgJ6Eh-dpHysvHrA"
    private lateinit var model: GenerativeModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        model = GenerativeModel(ho
            modelName = "gemini-1.5-flash",
            apiKey = apiKey
        )

        val tvChat = findViewById<TextView>(R.id.tvChat)
        val etPrompt = findViewById<EditText>(R.id.etPrompt)
        val btnSend = findViewById<Button>(R.id.btnSend)

        btnSend.setOnClickListener {
            val prompt = etPrompt.text.toString().trim()
            if (prompt.isNotEmpty()) {
                tvChat.append("\n\nYou: $prompt\nMyra: Thinking...")
                etPrompt.text.clear()

                lifecycleScope.launch {
                    try {
                        val response = model.generateContent(prompt)
                        val reply = response.text ?: "No response"
                        tvChat.text = tvChat.text.toString().replace("Myra: Thinking...", "Myra: $reply")
                    } catch (e: Exception) {
                        tvChat.text = tvChat.text.toString().replace("Myra: Thinking...", "Error: ${e.localizedMessage}")
                    }
                }
            }
        }
    }
}
