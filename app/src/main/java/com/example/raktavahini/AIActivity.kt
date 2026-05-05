package com.example.raktavahini

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AIActivity : AppCompatActivity() {

    private val bloodGroups = listOf("AB+", "AB-", "A+", "A-", "B+", "B-", "O+", "O-")

    private val cities = listOf(
        "Bangalore", "Bengaluru", "Mysore", "Mysuru",
        "Chennai", "Mumbai", "Delhi", "Hyderabad",
        "Kolkata", "Pune", "Mangalore"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai)

        val tvResult = findViewById<TextView>(R.id.tvResult)

        findViewById<Button>(R.id.btnAI).setOnClickListener {

            val input = findViewById<EditText>(R.id.etAI).text.toString().trim()

            if (input.isEmpty()) {
                Toast.makeText(this, "Please describe your need", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Detect blood group
            var detectedBlood = ""
            for (group in bloodGroups) {
                if (input.contains(group, ignoreCase = true)) {
                    detectedBlood = group
                    break
                }
            }

            // Detect city
            var detectedCity = ""
            for (city in cities) {
                if (input.contains(city, ignoreCase = true)) {
                    detectedCity = city
                    break
                }
            }

            if (detectedBlood.isEmpty()) {
                tvResult.text = "❌ Could not detect blood group. Try: 'Need O+ blood'"
            } else {
                tvResult.text = "✅ Detected: $detectedBlood ${if (detectedCity.isNotEmpty()) "in $detectedCity" else ""}"

                val intent = Intent(this, SearchActivity::class.java)
                intent.putExtra("blood", detectedBlood)
                intent.putExtra("location", detectedCity)
                startActivity(intent)
            }
        }
    }
}